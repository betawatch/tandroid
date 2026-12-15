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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv6(int i, ArrayList arrayList, HashMap hashMap, xmc xmcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = xmcVar;
    }

    private final void a() {
        ie4 ie4Var = (ie4) this.c;
        yd4 yd4Var = (yd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ie4Var.k;
        int i2 = this.b;
        if (i2 == i && ie4Var.f && yd4Var != null) {
            yd4Var.run();
        }
        ie4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        mr4 mr4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        xmc xmcVar = (xmc) this.d;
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
                    arrayList.add(Long.valueOf(si3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            mr4Var = new mr4(eVar, i, arrayList);
        } else {
            mr4Var = new mr4(eVar, i, null);
        }
        mr4Var.s2 = xmcVar;
        eVar.showDialog(mr4Var);
    }

    private final void c() {
        y95 y95Var = (y95) this.c;
        t9d t9dVar = (t9d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (y95Var.c(t9dVar, i)) {
            y95Var.f(str);
            return;
        }
        y95Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        x95 x95Var = (x95) this.c;
        t9d t9dVar = (t9d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        y95 y95Var = x95Var.c;
        if (y95Var.c(t9dVar, this.b)) {
            c cVar = y95Var.c;
            String str = y95Var.b;
            dx3 dx3Var = y95Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                ct8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                y95Var.d(sb.toString());
                y95Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                y95Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(y95Var.f, jSONObject.optString("id"))) {
                    y95Var.e = true;
                    y95Var.j = 0;
                    y95Var.l = SystemClock.elapsedRealtime();
                    bm.r(y95Var.o);
                    bm.r(dx3Var);
                    bm.g3(dx3Var, 15000L);
                    y95Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                y95Var.d("received pong");
                y95Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!y95Var.e) {
                y95Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    y95Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = ct8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                y95Var.d(p.toString());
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
                        y95Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        ak5 ak5Var = (ak5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ak5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            bm.f3(new vc5(ak5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = hi6.D0().S0(lowerCase, true, false);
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
                C1 = ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = lj7.s1(ak5Var.x.a).X1(Long.valueOf(C1));
            if (!rlc.D(X1)) {
                String lowerCase2 = rlc.r(X1).toLowerCase();
                String S02 = hi6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || ps9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || ps9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = rlc.p(X1);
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
        bm.f3(new vc5(ak5Var, i, arrayList2, b));
    }

    private final void f() {
        nl5 nl5Var = (nl5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = nl5Var.Q;
        ArrayList arrayList = nl5Var.R;
        if (this.b == nl5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            nl5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    nl5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    nl5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                nl5Var.c0 = messages_messages.next_rate;
                lj7.s1(i).k4(messages_messages.users, false);
                lj7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    ab7 ab7Var = new ab7(i, messages_messages.messages.get(i2), false, true);
                    ab7Var.O5(str, true);
                    arrayList.add(ab7Var);
                }
                nl5Var.Y = arrayList.size() >= nl5Var.Z;
                nl5Var.X();
            } else {
                nl5Var.Y = true;
                nl5Var.Z = arrayList.size();
            }
            nl5Var.O(true);
            if (isEmpty) {
                ((a6a) nl5Var).f0.w0.g1(0, 0);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09f5  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r14v18, types: [int, short] */
    /* JADX WARN: Type inference failed for: r14v21, types: [int, short] */
    /* JADX WARN: Type inference failed for: r14v24, types: [int, short] */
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
        ws1 ws1Var;
        TLRPC.Document document;
        byte b = 5;
        byte b2 = 7;
        int i4 = 2;
        TLRPC.UserFull userFull = null;
        r11 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b3 = 1;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                py6 py6Var = (py6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    py6Var.c0[i5] = tL_messages_archivedStickers.count;
                    lj7.s1(py6Var.currentAccount).Z3.edit().putInt(ps9.j(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    py6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                lj7 lj7Var = (lj7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = lj7Var.z0;
                lj7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                dy7 dy7Var = lj7Var.getNotificationsController().h0;
                dy7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new w40((Object) dy7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    lj7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        lj7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    lj7Var.getNotificationCenter().k(46, new Object[0]);
                }
                lj7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                to6 to6Var = lj7Var.X4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) to6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = rlc.q(userFull2);
                    if (!rlc.d(requirementToContact, q)) {
                        if (q == null) {
                            to6Var.l(j2);
                        } else {
                            to6Var.k(j2, q);
                        }
                        z = true;
                        lj7Var.l4.N(user.id);
                        d7b.v(lj7Var.currentAccount, false).N(userFull2);
                        lj7Var.j1.remove(Long.valueOf(user.id));
                        lj7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + rlc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        lj7Var.k4(arrayList, false);
                        lj7Var.getMessagesStorage().q1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + rlc.p(userFull2.user))) {
                            i = 2;
                            lj7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            lj7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            lj7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        rv7 notificationCenter = lj7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            lj7Var.getNotificationCenter().k(rv7.l3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) lj7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    lj7Var.i5(null);
                                    lj7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    lj7Var.getNotificationCenter().k(3, new Object[0]);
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
                lj7Var.l4.N(user.id);
                d7b.v(lj7Var.currentAccount, false).N(userFull2);
                lj7Var.j1.remove(Long.valueOf(user.id));
                lj7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + rlc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                lj7Var.k4(arrayList2, false);
                lj7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + rlc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    lj7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                rv7 notificationCenter2 = lj7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) lj7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                er5 er5Var = (er5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                dr5 dr5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) ds1.p(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (er5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                z97 z97Var = new z97(r13, true, r13, dr5Var);
                                actionBarLayout.f0 = z97Var;
                                z97Var.L = true;
                                z97 z97Var2 = new z97(1, true, r13, dr5Var);
                                actionBarLayout.g0 = z97Var2;
                                z97Var2.L = true;
                            }
                            ew1 ew1Var = er5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) dr5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) dr5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, ew1Var.l(i14, r13));
                            }
                        }
                        ArrayList<gzb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof vy0) {
                            actionBarLayout.c(((vy0) dialog2).P());
                        } else if (dialog2 instanceof hz) {
                            actionBarLayout.c(((hz) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (er5Var.h != null) {
                                ew1 ew1Var2 = er5Var.m;
                                if (ew1Var2 != null) {
                                    actionBarLayout.e0(ew1Var2);
                                }
                                er5Var.h.run();
                            }
                            ew1 ew1Var3 = er5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = ew1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(cyb.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int i16 = ew1Var3 != null ? ew1Var3.i(i15) : cyb.v0(null, i15, true);
                                            int i17 = actionBarLayout.l0[i15];
                                            if (i16 != i17 && ActionBarLayout.w(i15, i17, i16)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i18 = actionBarLayout.p0;
                                                iArr5[i18] = i15;
                                                actionBarLayout.n0[i18] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i18] = i16;
                                                actionBarLayout.p0 = i18 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Throwable th) {
                                        actionBarLayout.l0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    bg4.g(e, true);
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
                        } else if (dialog3 instanceof hz) {
                            actionBarLayout.a(((hz) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r13 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!er5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (er5Var.d) {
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
                        yv1 yv1Var = er5Var.j;
                        if (yv1Var != null) {
                            yv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i20 = cyb.a;
                    cyb.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    yv1 yv1Var2 = er5Var.i;
                    if (yv1Var2 != null) {
                        yv1Var2.run();
                    }
                    bw1 bw1Var = er5Var.k;
                    actionBarLayout.h0 = bw1Var;
                    if (bw1Var != null) {
                        ew1 ew1Var4 = bw1Var.a;
                        ew1Var4.z.A0.invalidate();
                        ew1Var4.m.K = 0.0f;
                        ew1Var4.n.K = 0.0f;
                        ew1Var4.u(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, er5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(er5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                bv bvVar = (bv) this.c;
                int i21 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                bvVar.a(0, false);
                dk.c0(i21, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i22 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i22 == oVar.Y0) {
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
                pj6 pj6Var = (pj6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = pj6Var.f;
                if (i23 == pj6Var.s) {
                    pj6Var.w = false;
                    pj6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    xh0 xh0Var = pj6Var.n;
                    if (xh0Var != null) {
                        xh0Var.b();
                    }
                    pj6Var.f();
                    return;
                }
                return;
            case 6:
                bm.f3(new iy6(this.c, this.e, (Object) zl7.a0(this.b).k0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                bm.f3(new iy6((Object) zl7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                zw0 zw0Var = (zw0) this.c;
                int i24 = this.b;
                uw0 uw0Var = (uw0) this.d;
                ww0 ww0Var = (ww0) this.e;
                qga.B(zw0Var.N).q0(oga.g(dlc.h(zw0Var.N).f(), zw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    zw0.t(i24, uw0Var, ww0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 9:
                qa1 qa1Var = (qa1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    lj7.s1(i25).k4(tL_users_userFull.users, false);
                    lj7.s1(i25).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                hvc.m(user2, false, userFull3 != null && userFull3.video_calls_available, qa1Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                gw1 gw1Var = (gw1) this.c;
                gw1Var.getNotificationCenter().k(59, Long.valueOf(gw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(gw1Var.g5));
                gw1Var.P3 = null;
                return;
            case 12:
                gw1 gw1Var2 = (gw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                gw1 gw1Var3 = (gw1) this.e;
                gw1Var2.getClass();
                if (zArr[0] || i26 != gw1Var2.pd || !gw1Var2.U3 || gw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                bm.g3(new oo1(gw1Var2, (byte) 25), 200L);
                gw1Var2.presentFragment(gw1Var3);
                if (!gw1Var2.U7() || gw1Var3.hideKeyboardOnShow() || (ws1Var = gw1Var3.a0) == null || ws1Var.getEditField() == null) {
                    return;
                }
                gw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                gw1 gw1Var4 = (gw1) this.c;
                zl7 zl7Var = (zl7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    zl7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    zl7Var.p(e3, true);
                }
                gw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                k42 k42Var = (k42) this.c;
                int i28 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                o42 o42Var = k42Var.n;
                cv cvVar = o42Var.L;
                if (i28 == k42Var.h) {
                    if (i28 != -1) {
                        ig9 adapter = cvVar.getAdapter();
                        k42 k42Var2 = o42Var.R;
                        if (adapter != k42Var2) {
                            cvVar.setAdapter(k42Var2);
                        }
                    }
                    k42Var.d = arrayList7;
                    k42Var.e = arrayList8;
                    k42Var.f();
                    return;
                }
                return;
            case 15:
                u72 u72Var = (u72) this.c;
                t72 t72Var = (t72) this.d;
                tu6 tu6Var = (tu6) this.e;
                int i29 = this.b;
                v72 v72Var = u72Var.Q;
                ValueAnimator valueAnimator = v72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                v72Var.V = null;
                u72Var.H = 0.0f;
                u72Var.f(t72Var, tu6Var, i29);
                u72Var.j();
                u72Var.i(v72Var.e0, false);
                return;
            case 16:
                dk.D(((s06) this.c).e, (yxb) this.d, new qh(this.b, (ke2) this.e, b));
                return;
            case 17:
                by2 by2Var = (by2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = by2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    by2Var.getMessagesController().k4(privacyrules.users, false);
                    by2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i30) {
                        case 0:
                            by2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            by2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            by2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            by2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            by2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            by2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            by2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            by2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            by2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            by2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            by2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            by2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            by2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            by2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i30] = 2;
                } else {
                    iArr6[i30] = 0;
                }
                by2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                iz2 iz2Var = (iz2) this.c;
                dg9 dg9Var = (dg9) this.d;
                int i31 = this.b;
                yxb yxbVar = (yxb) this.e;
                if (iz2Var.j != null) {
                    dg9Var.setOnItemClickListener((rf9) null);
                    dg9Var.requestDisallowInterceptTouchEvent(true);
                    iz2Var.j = null;
                    iz2Var.m(bm.X(dg9Var.getContext()));
                    iz2Var.i = false;
                    View view = iz2Var.h;
                    if (view instanceof ucb) {
                        ucb ucbVar = (ucb) view;
                        TLRPC.Document sticker = ucbVar.getSticker();
                        jga stickerPath = ucbVar.getStickerPath();
                        String V = ab7.V(ucbVar.getSticker(), null, Integer.valueOf(iz2Var.r));
                        gz2 gz2Var = iz2Var.l;
                        iz2Var.j(sticker, stickerPath, V, gz2Var != null ? gz2Var.D(false) : null, null, i31, ucbVar.E, ucbVar.getParentObject(), iz2Var.c0, 0);
                        ucbVar.setScaled(true);
                    } else if (view instanceof rcb) {
                        rcb rcbVar = (rcb) view;
                        TLRPC.Document sticker2 = rcbVar.getSticker();
                        gz2 gz2Var2 = iz2Var.l;
                        iz2Var.j(sticker2, null, null, gz2Var2 != null ? gz2Var2.D(false) : null, null, i31, false, rcbVar.getParentObject(), yxbVar, 0);
                        rcbVar.setScaled(true);
                        iz2Var.i = rcbVar.h;
                    } else if (view instanceof mz2) {
                        mz2 mz2Var = (mz2) view;
                        TLRPC.Document document2 = mz2Var.getDocument();
                        gz2 gz2Var3 = iz2Var.l;
                        iz2Var.j(document2, null, null, gz2Var3 != null ? gz2Var3.D(true) : null, mz2Var.getBotInlineResult(), i31, false, mz2Var.getBotInlineResult() != null ? mz2Var.getInlineBot() : mz2Var.getParentObject(), yxbVar, 0);
                        if (i31 != 1 || iz2Var.m) {
                            mz2Var.setScaled(true);
                        }
                    } else if (view instanceof e14) {
                        TLRPC.Document document3 = ((e14) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            iz2Var.j(document3, null, ab7.V(document3, null, Integer.valueOf(iz2Var.r)), null, null, i31, false, null, yxbVar, 0);
                        }
                    } else if (view instanceof x44) {
                        bn span = ((x44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = qm.e(iz2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            iz2Var.j(document, null, ab7.V(document, null, Integer.valueOf(iz2Var.r)), null, null, i31, false, null, yxbVar, 0);
                        }
                    } else {
                        if (!(view instanceof apb)) {
                            return;
                        }
                        Drawable drawable2 = ((apb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof qm ? ((qm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            iz2Var.j(document5, null, ab7.V(document5, null, Integer.valueOf(iz2Var.r)), null, null, i31, false, null, yxbVar, 0);
                        }
                    }
                    try {
                        iz2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    gz2 gz2Var4 = iz2Var.l;
                    if (gz2Var4 != null) {
                        gz2Var4.r();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                int[] iArr7 = (int[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                int[] iArr8 = (int[]) this.e;
                int i32 = this.b;
                iArr7[0] = iArr7[0] + 1;
                Runnable runnable2 = runnableArr[0];
                if (runnable2 != null) {
                    bm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i32).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                lo3 lo3Var = (lo3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i33 = this.b;
                ub5 ub5Var = (ub5) this.e;
                ArrayList arrayList10 = lo3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - lo3Var.o0 >= 300) {
                    lo3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i34 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = lo3Var.b();
                    boolean z3 = lo3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i34) + i33) + 1;
                    ve3 ve3Var = lo3Var.j0;
                    if (ve3Var != null) {
                        ve3Var.c = (int) (z4 ? 45L : 200L);
                        ve3Var.d = (int) (z4 ? 80L : 200L);
                        ve3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    lo3Var.H0 = !z3;
                    ub5Var.setRightTextMargin(16);
                    String M0 = hi6.M0(lo3Var.H0 ? 2131744973 : 2131744974, null);
                    boolean z5 = lo3Var.H0;
                    mj mjVar = ub5Var.b;
                    mjVar.c(M0, true, z5);
                    mjVar.setVisibility(0);
                    lo3Var.p0 = null;
                    View view2 = (View) ub5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i35 = (!lo3Var.H0 ? i33 + min2 : i34 + i33) + 1;
                        int i36 = 0;
                        while (true) {
                            if (i36 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i36);
                                if (RecyclerView.T(childAt) == i35) {
                                    lo3Var.p0 = childAt;
                                } else {
                                    i36++;
                                }
                            }
                        }
                    }
                    int i37 = i33 + min2;
                    int i38 = i37 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (lo3Var.H0) {
                        lo3Var.q(i38, max);
                        if (z4) {
                            bm.g3(new f33(lo3Var, i37, b3), 350L);
                        } else {
                            lo3Var.g(i37);
                        }
                    } else {
                        lo3Var.g(i37);
                        lo3Var.p(i38, max);
                    }
                    vj3 vj3Var = lo3Var.q0;
                    if (vj3Var != null) {
                        bm.r(vj3Var);
                    }
                    if (!z4) {
                        lo3Var.n0 = false;
                        return;
                    }
                    lo3Var.n0 = true;
                    vj3 vj3Var2 = new vj3(lo3Var, view2, b2);
                    lo3Var.q0 = vj3Var2;
                    bm.g3(vj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                c6a c6aVar = (c6a) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = c6aVar.t0;
                if (i39 == c6aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    c6aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    c6aVar.x = messages_messages.next_rate;
                    c6aVar.E = str4;
                    lj7.s1(i40).k4(messages_messages.users, false);
                    lj7.s1(i40).d4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        c6aVar.y.add(new ab7(i40, messages_messages.messages.get(i41), false, true));
                    }
                    xl3 xl3Var = c6aVar.V;
                    if (xl3Var != null) {
                        xl3Var.d(c6aVar.E0 > 0, true);
                    }
                    c6aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (iq3) this.d, (String) this.e, (byte[]) this.c);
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
                int i42 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                om3 om3Var = (om3) this.e;
                String str5 = LaunchActivity.D1;
                rv7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (lj7.s1(launchActivity.P).C(bundle, om3Var, null, null)) {
                    launchActivity.u0(new gw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ mv6(cg9 cg9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = cg9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ mv6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ mv6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ mv6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ mv6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
