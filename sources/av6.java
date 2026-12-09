// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ av6(int i, ArrayList arrayList, HashMap hashMap, glc glcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = glcVar;
    }

    private final void a() {
        td4 td4Var = (td4) this.c;
        jd4 jd4Var = (jd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = td4Var.k;
        int i2 = this.b;
        if (i2 == i && td4Var.f && jd4Var != null) {
            jd4Var.run();
        }
        td4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        zq4 zq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        glc glcVar = (glc) this.d;
        if (eVar.getParentActivity() == null) {
            return;
        }
        boolean z = tLObject instanceof Vector;
        int i = this.b;
        if (z) {
            Vector vector = (Vector) tLObject;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                try {
                    arrayList.add(Long.valueOf(gi3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            zq4Var = new zq4(eVar, i, arrayList);
        } else {
            zq4Var = new zq4(eVar, i, null);
        }
        zq4Var.s2 = glcVar;
        eVar.showDialog(zq4Var);
    }

    private final void c() {
        g95 g95Var = (g95) this.c;
        y7d y7dVar = (y7d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (g95Var.c(y7dVar, i)) {
            g95Var.f(str);
            return;
        }
        g95Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        f95 f95Var = (f95) this.c;
        y7d y7dVar = (y7d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        g95 g95Var = f95Var.c;
        if (g95Var.c(y7dVar, this.b)) {
            c cVar = g95Var.c;
            String str = g95Var.b;
            qw3 qw3Var = g95Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                js8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                g95Var.d(sb.toString());
                g95Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                g95Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(g95Var.f, jSONObject.optString("id"))) {
                    g95Var.e = true;
                    g95Var.j = 0;
                    g95Var.l = SystemClock.elapsedRealtime();
                    bm.r(g95Var.o);
                    bm.r(qw3Var);
                    bm.g3(qw3Var, 15000L);
                    g95Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                g95Var.d("received pong");
                g95Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!g95Var.e) {
                g95Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    g95Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = js8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                g95Var.d(p.toString());
                if (!"transactions".equals(optString2)) {
                    cVar.X(jSONObject);
                    return;
                }
                if (str == null || (optJSONArray = jSONObject.optJSONArray("transactions")) == null) {
                    return;
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 != null && c.b(str, optJSONObject2.optString("account"))) {
                        jSONArray.put(optJSONObject2);
                    }
                }
                if (jSONArray.length() != 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                        jSONObject2.put("transactions", jSONArray);
                        cVar.X(jSONObject2);
                    } catch (JSONException unused) {
                        g95Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        ej5 ej5Var = (ej5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ej5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            bm.f3(new yb5(ej5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = kh6.D0().S0(lowerCase, true, false);
        if (lowerCase.equals(S0) || S0.length() == 0) {
            S0 = null;
        }
        int i2 = (S0 != null ? 1 : 0) + 1;
        String[] strArr = new String[i2];
        strArr[0] = lowerCase;
        if (S0 != null) {
            strArr[1] = S0;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            TLObject tLObject = (TLObject) arrayList.get(i3);
            if (tLObject instanceof TLRPC.ChatParticipant) {
                C1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                C1 = pa7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = xi7.s1(ej5Var.x.a).X1(Long.valueOf(C1));
            if (!bkc.D(X1)) {
                String lowerCase2 = bkc.r(X1).toLowerCase();
                String S02 = kh6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || op9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || op9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = bkc.p(X1);
                            if (p != null && p.startsWith(str2)) {
                                i5 = 2;
                            }
                        }
                        if (i5 != 0) {
                            arrayList2.add(tLObject);
                            break;
                        }
                        i4++;
                    }
                }
            }
            i3++;
            z = 0;
        }
        bm.f3(new yb5(ej5Var, i, arrayList2, b));
    }

    private final void f() {
        rk5 rk5Var = (rk5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = rk5Var.Q;
        ArrayList arrayList = rk5Var.R;
        if (this.b == rk5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            rk5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    rk5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    rk5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                rk5Var.c0 = messages_messages.next_rate;
                xi7.s1(i).k4(messages_messages.users, false);
                xi7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    pa7 pa7Var = new pa7(i, messages_messages.messages.get(i2), false, true);
                    pa7Var.L5(str, true);
                    arrayList.add(pa7Var);
                }
                rk5Var.Y = arrayList.size() >= rk5Var.Z;
                rk5Var.X();
            } else {
                rk5Var.Y = true;
                rk5Var.Z = arrayList.size();
            }
            rk5Var.O(true);
            if (isEmpty) {
                ((b5a) rk5Var).f0.w0.g1(0, 0);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09ef  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v23, types: [int, short] */
    /* JADX WARN: Type inference failed for: r13v26, types: [int, short] */
    /* JADX WARN: Type inference failed for: r13v29, types: [int, short] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TL_bots.BotInfo botInfo;
        int i2;
        int i3;
        TLRPC.Dialog dialog;
        e eVar;
        int[] iArr;
        ys1 ys1Var;
        TLRPC.Document document;
        byte b = 5;
        int i4 = 2;
        TLRPC.UserFull userFull = null;
        r10 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                dy6 dy6Var = (dy6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    dy6Var.c0[i5] = tL_messages_archivedStickers.count;
                    xi7.s1(dy6Var.currentAccount).Z3.edit().putInt(op9.k(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    dy6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                xi7 xi7Var = (xi7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = xi7Var.z0;
                xi7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                qx7 qx7Var = xi7Var.getNotificationsController().h0;
                qx7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new v40((Object) qx7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    xi7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        xi7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    xi7Var.getNotificationCenter().k(46, new Object[0]);
                }
                xi7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                wn6 wn6Var = xi7Var.X4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) wn6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = bkc.q(userFull2);
                    if (!bkc.d(requirementToContact, q)) {
                        if (q == null) {
                            wn6Var.l(j2);
                        } else {
                            wn6Var.k(j2, q);
                        }
                        z = true;
                        xi7Var.l4.N(user.id);
                        s5b.v(xi7Var.currentAccount, false).N(userFull2);
                        xi7Var.j1.remove(Long.valueOf(user.id));
                        xi7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + bkc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        xi7Var.k4(arrayList, false);
                        xi7Var.getMessagesStorage().o1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + bkc.p(userFull2.user))) {
                            i = 2;
                            xi7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            xi7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            xi7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        dv7 notificationCenter = xi7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            xi7Var.getNotificationCenter().k(dv7.l3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) xi7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    xi7Var.i5(null);
                                    xi7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    xi7Var.getNotificationCenter().k(3, new Object[0]);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                z = false;
                xi7Var.l4.N(user.id);
                s5b.v(xi7Var.currentAccount, false).N(userFull2);
                xi7Var.j1.remove(Long.valueOf(user.id));
                xi7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + bkc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                xi7Var.k4(arrayList2, false);
                xi7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + bkc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    xi7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                dv7 notificationCenter2 = xi7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) xi7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                iq5 iq5Var = (iq5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                hq5 hq5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) nq1.o(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (iq5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                n97 n97Var = new n97(r12, true, r12, hq5Var);
                                actionBarLayout.f0 = n97Var;
                                n97Var.L = true;
                                n97 n97Var2 = new n97(1, true, r12, hq5Var);
                                actionBarLayout.g0 = n97Var2;
                                n97Var2.L = true;
                            }
                            iw1 iw1Var = iq5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) hq5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) hq5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, iw1Var.a(i14, r12));
                            }
                        }
                        ArrayList<nxb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof vy0) {
                            actionBarLayout.c(((vy0) dialog2).P());
                        } else if (dialog2 instanceof iz) {
                            actionBarLayout.c(((iz) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (iq5Var.h != null) {
                                iw1 iw1Var2 = iq5Var.m;
                                if (iw1Var2 != null) {
                                    actionBarLayout.f0(iw1Var2);
                                }
                                iq5Var.h.run();
                            }
                            iw1 iw1Var3 = iq5Var.m;
                            actionBarLayout.p0 = r12;
                            actionBarLayout.q0 = iw1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(nwb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int j3 = iw1Var3 != null ? iw1Var3.j(i15) : nwb.x0(null, i15, true);
                                            int i16 = actionBarLayout.l0[i15];
                                            if (j3 != i16 && ActionBarLayout.x(i15, i16, j3)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i17 = actionBarLayout.p0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.n0[i17] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i17] = j3;
                                                actionBarLayout.p0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Throwable th) {
                                        actionBarLayout.l0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                    actionBarLayout.p0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.l0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof vy0) {
                            actionBarLayout.a(((vy0) dialog3).P());
                        } else if (dialog3 instanceof iz) {
                            actionBarLayout.a(((iz) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!iq5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (iq5Var.d) {
                        actionBarLayout.setThemeAnimationValue(1.0f);
                        actionBarLayout.i0.clear();
                        actionBarLayout.c0.clear();
                        actionBarLayout.d0.clear();
                        actionBarLayout.k0.clear();
                        actionBarLayout.p0 = 0;
                        actionBarLayout.q0 = null;
                        actionBarLayout.l0 = null;
                        actionBarLayout.j0 = null;
                        actionBarLayout.h0 = null;
                        cw1 cw1Var = iq5Var.j;
                        if (cw1Var != null) {
                            cw1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = nwb.a;
                    nwb.km = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    cw1 cw1Var2 = iq5Var.i;
                    if (cw1Var2 != null) {
                        cw1Var2.run();
                    }
                    fw1 fw1Var = iq5Var.k;
                    actionBarLayout.h0 = fw1Var;
                    if (fw1Var != null) {
                        iw1 iw1Var4 = fw1Var.a;
                        iw1Var4.G.A0.invalidate();
                        iw1Var4.t.K = 0.0f;
                        iw1Var4.u.K = 0.0f;
                        iw1Var4.u(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, iq5Var, b2));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(iq5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                bv bvVar = (bv) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                bvVar.a(0, false);
                dk.c0(i20, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == oVar.Y0) {
                    oVar.b0(true);
                    oVar.F = arrayList3;
                    oVar.G = str2;
                    oVar.v0[0].c.E.clear();
                    oVar.v0[0].b.m1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                si6 si6Var = (si6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = si6Var.f;
                if (i22 == si6Var.s) {
                    si6Var.w = false;
                    si6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    wh0 wh0Var = si6Var.n;
                    if (wh0Var != null) {
                        wh0Var.b();
                    }
                    si6Var.f();
                    return;
                }
                return;
            case 6:
                bm.f3(new wx6(this.c, this.e, (Object) ml7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                bm.f3(new wx6((Object) ml7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                zw0 zw0Var = (zw0) this.c;
                int i23 = this.b;
                vw0 vw0Var = (vw0) this.d;
                xw0 xw0Var = (xw0) this.e;
                qfa.B(zw0Var.N).q0(ofa.g(njc.h(zw0Var.N).f(), zw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    zw0.t(i23, vw0Var, xw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 9:
                na1 na1Var = (na1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    xi7.s1(i24).k4(tL_users_userFull.users, false);
                    xi7.s1(i24).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                ptc.m(user2, false, userFull3 != null && userFull3.video_calls_available, na1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                kw1 kw1Var = (kw1) this.c;
                kw1Var.getNotificationCenter().k(59, Long.valueOf(kw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(kw1Var.g5));
                kw1Var.P3 = null;
                return;
            case 12:
                kw1 kw1Var2 = (kw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                kw1 kw1Var3 = (kw1) this.e;
                kw1Var2.getClass();
                if (zArr[0] || i25 != kw1Var2.md || !kw1Var2.U3 || kw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                bm.g3(new so1(kw1Var2, (byte) 25), 200L);
                kw1Var2.presentFragment(kw1Var3);
                if (!kw1Var2.X7() || kw1Var3.hideKeyboardOnShow() || (ys1Var = kw1Var3.a0) == null || ys1Var.getEditField() == null) {
                    return;
                }
                kw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                kw1 kw1Var4 = (kw1) this.c;
                ml7 ml7Var = (ml7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j4 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ml7Var.V(String.valueOf(j4), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    ml7Var.p(e3, true);
                }
                kw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                o42 o42Var = (o42) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                s42 s42Var = o42Var.n;
                cv cvVar = s42Var.L;
                if (i27 == o42Var.h) {
                    if (i27 != -1) {
                        mf9 adapter = cvVar.getAdapter();
                        o42 o42Var2 = s42Var.R;
                        if (adapter != o42Var2) {
                            cvVar.setAdapter(o42Var2);
                        }
                    }
                    o42Var.d = arrayList7;
                    o42Var.e = arrayList8;
                    o42Var.f();
                    return;
                }
                return;
            case 15:
                x72 x72Var = (x72) this.c;
                w72 w72Var = (w72) this.d;
                hu6 hu6Var = (hu6) this.e;
                int i28 = this.b;
                y72 y72Var = x72Var.Q;
                ValueAnimator valueAnimator = y72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                y72Var.V = null;
                x72Var.H = 0.0f;
                x72Var.f(w72Var, hu6Var, i28);
                x72Var.j();
                x72Var.i(y72Var.e0, false);
                return;
            case 16:
                dk.D(((wz5) this.c).e, (iwb) this.d, new qh(this.b, (ge2) this.e, b));
                return;
            case 17:
                sx2 sx2Var = (sx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = sx2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    sx2Var.getMessagesController().k4(privacyrules.users, false);
                    sx2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            sx2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            sx2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            sx2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            sx2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            sx2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            sx2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            sx2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            sx2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            sx2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            sx2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            sx2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            sx2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            sx2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            sx2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                sx2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                yy2 yy2Var = (yy2) this.c;
                hf9 hf9Var = (hf9) this.d;
                int i30 = this.b;
                iwb iwbVar = (iwb) this.e;
                if (yy2Var.j != null) {
                    hf9Var.setOnItemClickListener((ve9) null);
                    hf9Var.requestDisallowInterceptTouchEvent(true);
                    yy2Var.j = null;
                    yy2Var.m(bm.X(hf9Var.getContext()));
                    yy2Var.i = false;
                    View view = yy2Var.h;
                    if (view instanceof ibb) {
                        ibb ibbVar = (ibb) view;
                        TLRPC.Document sticker = ibbVar.getSticker();
                        jfa stickerPath = ibbVar.getStickerPath();
                        String V = pa7.V(ibbVar.getSticker(), null, Integer.valueOf(yy2Var.r));
                        wy2 wy2Var = yy2Var.l;
                        yy2Var.j(sticker, stickerPath, V, wy2Var != null ? wy2Var.E(false) : null, null, i30, ibbVar.E, ibbVar.getParentObject(), yy2Var.c0, 0);
                        ibbVar.setScaled(true);
                    } else if (view instanceof fbb) {
                        fbb fbbVar = (fbb) view;
                        TLRPC.Document sticker2 = fbbVar.getSticker();
                        wy2 wy2Var2 = yy2Var.l;
                        yy2Var.j(sticker2, null, null, wy2Var2 != null ? wy2Var2.E(false) : null, null, i30, false, fbbVar.getParentObject(), iwbVar, 0);
                        fbbVar.setScaled(true);
                        yy2Var.i = fbbVar.h;
                    } else if (view instanceof cz2) {
                        cz2 cz2Var = (cz2) view;
                        TLRPC.Document document2 = cz2Var.getDocument();
                        wy2 wy2Var3 = yy2Var.l;
                        yy2Var.j(document2, null, null, wy2Var3 != null ? wy2Var3.E(true) : null, cz2Var.getBotInlineResult(), i30, false, cz2Var.getBotInlineResult() != null ? cz2Var.getInlineBot() : cz2Var.getParentObject(), iwbVar, 0);
                        if (i30 != 1 || yy2Var.m) {
                            cz2Var.setScaled(true);
                        }
                    } else if (view instanceof r04) {
                        TLRPC.Document document3 = ((r04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            yy2Var.j(document3, null, pa7.V(document3, null, Integer.valueOf(yy2Var.r)), null, null, i30, false, null, iwbVar, 0);
                        }
                    } else if (view instanceof j44) {
                        bn span = ((j44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = qm.e(yy2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            yy2Var.j(document, null, pa7.V(document, null, Integer.valueOf(yy2Var.r)), null, null, i30, false, null, iwbVar, 0);
                        }
                    } else {
                        if (!(view instanceof mnb)) {
                            return;
                        }
                        Drawable drawable2 = ((mnb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof qm ? ((qm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            yy2Var.j(document5, null, pa7.V(document5, null, Integer.valueOf(yy2Var.r)), null, null, i30, false, null, iwbVar, 0);
                        }
                    }
                    try {
                        yy2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    wy2 wy2Var4 = yy2Var.l;
                    if (wy2Var4 != null) {
                        wy2Var4.q();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                int[] iArr7 = (int[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                int[] iArr8 = (int[]) this.e;
                int i31 = this.b;
                iArr7[0] = iArr7[0] + 1;
                Runnable runnable2 = runnableArr[0];
                if (runnable2 != null) {
                    bm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                zn3 zn3Var = (zn3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                bb5 bb5Var = (bb5) this.e;
                ArrayList arrayList10 = zn3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - zn3Var.o0 >= 300) {
                    zn3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = zn3Var.b();
                    boolean z3 = zn3Var.H0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    je3 je3Var = zn3Var.j0;
                    if (je3Var != null) {
                        je3Var.c = (int) (z4 ? 45L : 200L);
                        je3Var.d = (int) (z4 ? 80L : 200L);
                        je3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    zn3Var.H0 = !z3;
                    bb5Var.setRightTextMargin(16);
                    String M0 = kh6.M0(zn3Var.H0 ? 2131745003 : 2131745004, null);
                    boolean z5 = zn3Var.H0;
                    mj mjVar = bb5Var.b;
                    mjVar.c(M0, true, z5);
                    mjVar.setVisibility(0);
                    zn3Var.p0 = null;
                    View view2 = (View) bb5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!zn3Var.H0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.S(childAt) == i34) {
                                    zn3Var.p0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (zn3Var.H0) {
                        zn3Var.q(i37, max);
                        if (z4) {
                            bm.g3(new v23(zn3Var, i36, b2), 350L);
                        } else {
                            zn3Var.g(i36);
                        }
                    } else {
                        zn3Var.g(i36);
                        zn3Var.p(i37, max);
                    }
                    gg3 gg3Var = zn3Var.q0;
                    if (gg3Var != null) {
                        bm.r(gg3Var);
                    }
                    if (!z4) {
                        zn3Var.n0 = false;
                        return;
                    }
                    zn3Var.n0 = true;
                    gg3 gg3Var2 = new gg3(zn3Var, view2, (byte) 9);
                    zn3Var.q0 = gg3Var2;
                    bm.g3(gg3Var2, 400L);
                    return;
                }
                return;
            case 21:
                d5a d5aVar = (d5a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = d5aVar.t0;
                if (i38 == d5aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    d5aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    d5aVar.x = messages_messages.next_rate;
                    d5aVar.E = str4;
                    xi7.s1(i39).k4(messages_messages.users, false);
                    xi7.s1(i39).d4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        d5aVar.y.add(new pa7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    kl3 kl3Var = d5aVar.V;
                    if (kl3Var != null) {
                        kl3Var.d(d5aVar.E0 > 0, true);
                    }
                    d5aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (up3) this.d, (String) this.e, (byte[]) this.c);
                return;
            case 23:
                a();
                return;
            case 24:
                b();
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i41 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                bm3 bm3Var = (bm3) this.e;
                String str5 = LaunchActivity.C1;
                dv7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (xi7.s1(launchActivity.P).C(bundle, bm3Var, null, null)) {
                    launchActivity.u0(new kw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ av6(gf9 gf9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = gf9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ av6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ av6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ av6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ av6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
