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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dt6(int i, ArrayList arrayList, HashMap hashMap, pic picVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = picVar;
    }

    private final void a() {
        ad4 ad4Var = (ad4) this.c;
        qc4 qc4Var = (qc4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ad4Var.k;
        int i2 = this.b;
        if (i2 == i && ad4Var.f && qc4Var != null) {
            qc4Var.run();
        }
        ad4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        hq4 hq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        pic picVar = (pic) this.d;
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
                    arrayList.add(Long.valueOf(uh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            hq4Var = new hq4(eVar, i, arrayList);
        } else {
            hq4Var = new hq4(eVar, i, null);
        }
        hq4Var.s2 = picVar;
        eVar.showDialog(hq4Var);
    }

    private final void c() {
        l75 l75Var = (l75) this.c;
        h5d h5dVar = (h5d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (l75Var.c(h5dVar, i)) {
            l75Var.f(str);
            return;
        }
        l75Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        k75 k75Var = (k75) this.c;
        h5d h5dVar = (h5d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        l75 l75Var = k75Var.c;
        if (l75Var.c(h5dVar, this.b)) {
            c cVar = l75Var.c;
            String str = l75Var.b;
            fw3 fw3Var = l75Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                np8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                l75Var.d(sb.toString());
                l75Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                l75Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(l75Var.f, jSONObject.optString("id"))) {
                    l75Var.e = true;
                    l75Var.j = 0;
                    l75Var.l = SystemClock.elapsedRealtime();
                    ol.r(l75Var.o);
                    ol.r(fw3Var);
                    ol.e3(fw3Var, 15000L);
                    l75Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                l75Var.d("received pong");
                l75Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!l75Var.e) {
                l75Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    l75Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = np8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                l75Var.d(p.toString());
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
                        l75Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long B1;
        kh5 kh5Var = (kh5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        kh5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            ol.d3(new da5(kh5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = of6.D0().S0(lowerCase, true, false);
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
                B1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                B1 = s87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = yg7.s1(kh5Var.x.a).X1(Long.valueOf(B1));
            if (!lhc.D(X1)) {
                String lowerCase2 = lhc.r(X1).toLowerCase();
                String S02 = of6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || cn9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || cn9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = lhc.p(X1);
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
        ol.d3(new da5(kh5Var, i, arrayList2, b));
    }

    private final void f() {
        xi5 xi5Var = (xi5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = xi5Var.Q;
        ArrayList arrayList = xi5Var.R;
        if (this.b == xi5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            xi5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    xi5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    xi5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                xi5Var.c0 = messages_messages.next_rate;
                yg7.s1(i).i4(messages_messages.users, false);
                yg7.s1(i).b4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    s87 s87Var = new s87(i, messages_messages.messages.get(i2), false, true);
                    s87Var.K5(str, true);
                    arrayList.add(s87Var);
                }
                xi5Var.Y = arrayList.size() >= xi5Var.Z;
                xi5Var.X();
            } else {
                xi5Var.Y = true;
                xi5Var.Z = arrayList.size();
            }
            xi5Var.O(true);
            if (isEmpty) {
                ((p2a) xi5Var).f0.w0.g1(0, 0);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09f3  */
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
        ns1 ns1Var;
        TLRPC.Document document;
        byte b = 5;
        byte b2 = 8;
        int i4 = 2;
        TLRPC.UserFull userFull = null;
        r11 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b3 = 1;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                gw6 gw6Var = (gw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    gw6Var.c0[i5] = tL_messages_archivedStickers.count;
                    yg7.s1(gw6Var.currentAccount).X3.edit().putInt(cn9.k(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    gw6Var.getNotificationCenter().k(89, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                yg7 yg7Var = (yg7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = yg7Var.x0;
                yg7Var.E4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                tu7 tu7Var = yg7Var.getNotificationsController().h0;
                tu7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.c(new k40((Object) tu7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    yg7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        yg7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    yg7Var.getNotificationCenter().k(44, new Object[0]);
                }
                yg7Var.b1.k(user.id, userFull2);
                long j2 = user.id;
                zl6 zl6Var = yg7Var.T4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) zl6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = lhc.q(userFull2);
                    if (!lhc.d(requirementToContact, q)) {
                        if (q == null) {
                            zl6Var.l(j2);
                        } else {
                            zl6Var.k(j2, q);
                        }
                        z = true;
                        yg7Var.j4.M(user.id);
                        b3b.v(yg7Var.currentAccount, false).N(userFull2);
                        yg7Var.h1.remove(Long.valueOf(user.id));
                        yg7Var.i1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + lhc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        yg7Var.i4(arrayList, false);
                        yg7Var.getMessagesStorage().n1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + lhc.p(userFull2.user))) {
                            i = 2;
                            yg7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            yg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            yg7Var.getNotificationCenter().k(67, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        ds7 notificationCenter = yg7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(68, objArr);
                        if (z) {
                            yg7Var.getNotificationCenter().k(ds7.j3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) yg7Var.R.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    yg7Var.g5(null);
                                    yg7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    yg7Var.getNotificationCenter().k(3, new Object[0]);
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
                yg7Var.j4.M(user.id);
                b3b.v(yg7Var.currentAccount, false).N(userFull2);
                yg7Var.h1.remove(Long.valueOf(user.id));
                yg7Var.i1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + lhc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                yg7Var.i4(arrayList2, false);
                yg7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + lhc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    yg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                ds7 notificationCenter2 = yg7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(68, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) yg7Var.R.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                po5 po5Var = (po5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                oo5 oo5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) cq1.m(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (po5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                r77 r77Var = new r77(r13, true, r13, oo5Var);
                                actionBarLayout.f0 = r77Var;
                                r77Var.L = true;
                                r77 r77Var2 = new r77(1, true, r13, oo5Var);
                                actionBarLayout.g0 = r77Var2;
                                r77Var2.L = true;
                            }
                            zv1 zv1Var = po5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) oo5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) oo5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, zv1Var.a(i14, r13));
                            }
                        }
                        ArrayList<wub> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof ky0) {
                            actionBarLayout.c(((ky0) dialog2).P());
                        } else if (dialog2 instanceof wy) {
                            actionBarLayout.c(((wy) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (po5Var.h != null) {
                                zv1 zv1Var2 = po5Var.m;
                                if (zv1Var2 != null) {
                                    actionBarLayout.f0(zv1Var2);
                                }
                                po5Var.h.run();
                            }
                            zv1 zv1Var3 = po5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = zv1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(wtb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int i16 = zv1Var3 != null ? zv1Var3.i(i15) : wtb.w0(null, i15, true);
                                            int i17 = actionBarLayout.l0[i15];
                                            if (i16 != i17 && ActionBarLayout.x(i15, i17, i16)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i18 = actionBarLayout.p0;
                                                iArr5[i18] = i15;
                                                actionBarLayout.n0[i18] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i18] = i16;
                                                actionBarLayout.p0 = i18 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        actionBarLayout.p0 = 0;
                                        iArr = null;
                                    }
                                    actionBarLayout.l0 = iArr;
                                } catch (Throwable th) {
                                    actionBarLayout.l0 = null;
                                    throw th;
                                }
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof ky0) {
                            actionBarLayout.a(((ky0) dialog3).P());
                        } else if (dialog3 instanceof wy) {
                            actionBarLayout.a(((wy) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r13 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!po5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (po5Var.d) {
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
                        tv1 tv1Var = po5Var.j;
                        if (tv1Var != null) {
                            tv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i20 = wtb.a;
                    wtb.mm = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    tv1 tv1Var2 = po5Var.i;
                    if (tv1Var2 != null) {
                        tv1Var2.run();
                    }
                    wv1 wv1Var = po5Var.k;
                    actionBarLayout.h0 = wv1Var;
                    if (wv1Var != null) {
                        zv1 zv1Var4 = wv1Var.a;
                        zv1Var4.G.A0.invalidate();
                        zv1Var4.t.K = 0.0f;
                        zv1Var4.u.K = 0.0f;
                        zv1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, po5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(po5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                qu quVar = (qu) this.c;
                int i21 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                quVar.a(0, false);
                qj.c0(i21, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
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
                wg6 wg6Var = (wg6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = wg6Var.f;
                if (i23 == wg6Var.s) {
                    wg6Var.w = false;
                    wg6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    lh0 lh0Var = wg6Var.n;
                    if (lh0Var != null) {
                        lh0Var.b();
                    }
                    wg6Var.f();
                    return;
                }
                return;
            case 6:
                ol.d3(new zv6(this.c, this.e, (Object) oj7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                ol.d3(new zv6((Object) oj7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                ow0 ow0Var = (ow0) this.c;
                int i24 = this.b;
                kw0 kw0Var = (kw0) this.d;
                mw0 mw0Var = (mw0) this.e;
                cda.B(ow0Var.N).q0(ada.g(xgc.h(ow0Var.N).f(), ow0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    ow0.t(i24, kw0Var, mw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 9:
                ca1 ca1Var = (ca1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    yg7.s1(i25).i4(tL_users_userFull.users, false);
                    yg7.s1(i25).b4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                arc.m(user2, false, userFull3 != null && userFull3.video_calls_available, ca1Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                bw1 bw1Var = (bw1) this.c;
                bw1Var.getNotificationCenter().k(57, Long.valueOf(bw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(bw1Var.g5));
                bw1Var.P3 = null;
                return;
            case 12:
                bw1 bw1Var2 = (bw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                bw1 bw1Var3 = (bw1) this.e;
                bw1Var2.getClass();
                if (zArr[0] || i26 != bw1Var2.hd || !bw1Var2.U3 || bw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                ol.e3(new ho1(bw1Var2, (byte) 23), 200L);
                bw1Var2.presentFragment(bw1Var3);
                if (!bw1Var2.X7() || bw1Var3.hideKeyboardOnShow() || (ns1Var = bw1Var3.a0) == null || ns1Var.getEditField() == null) {
                    return;
                }
                bw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                bw1 bw1Var4 = (bw1) this.c;
                oj7 oj7Var = (oj7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    oj7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    oj7Var.p(e3, true);
                }
                bw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                f42 f42Var = (f42) this.c;
                int i28 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                j42 j42Var = f42Var.n;
                ru ruVar = j42Var.L;
                if (i28 == f42Var.h) {
                    if (i28 != -1) {
                        rc9 adapter = ruVar.getAdapter();
                        f42 f42Var2 = j42Var.R;
                        if (adapter != f42Var2) {
                            ruVar.setAdapter(f42Var2);
                        }
                    }
                    f42Var.d = arrayList7;
                    f42Var.e = arrayList8;
                    f42Var.f();
                    return;
                }
                return;
            case 15:
                o72 o72Var = (o72) this.c;
                n72 n72Var = (n72) this.d;
                ks6 ks6Var = (ks6) this.e;
                int i29 = this.b;
                p72 p72Var = o72Var.Q;
                ValueAnimator valueAnimator = p72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                p72Var.V = null;
                o72Var.H = 0.0f;
                o72Var.f(n72Var, ks6Var, i29);
                o72Var.j();
                o72Var.i(p72Var.e0, false);
                return;
            case 16:
                qj.D(((by5) this.c).e, (rtb) this.d, new dh(this.b, (wd2) this.e, b));
                return;
            case 17:
                ix2 ix2Var = (ix2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = ix2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    ix2Var.getMessagesController().i4(privacyrules.users, false);
                    ix2Var.getMessagesController().b4(privacyrules.chats, false);
                    switch (i30) {
                        case 0:
                            ix2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            ix2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            ix2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            ix2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            ix2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            ix2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            ix2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            ix2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            ix2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            ix2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            ix2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            ix2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            ix2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            ix2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i30] = 2;
                } else {
                    iArr6[i30] = 0;
                }
                ix2Var.getNotificationCenter().k(48, new Object[0]);
                return;
            case 18:
                oy2 oy2Var = (oy2) this.c;
                lc9 lc9Var = (lc9) this.d;
                int i31 = this.b;
                rtb rtbVar = (rtb) this.e;
                if (oy2Var.j != null) {
                    lc9Var.setOnItemClickListener((zb9) null);
                    lc9Var.requestDisallowInterceptTouchEvent(true);
                    oy2Var.j = null;
                    oy2Var.m(ol.X(lc9Var.getContext()));
                    oy2Var.i = false;
                    View view = oy2Var.h;
                    if (view instanceof q8b) {
                        q8b q8bVar = (q8b) view;
                        TLRPC.Document sticker = q8bVar.getSticker();
                        vca stickerPath = q8bVar.getStickerPath();
                        String V = s87.V(q8bVar.getSticker(), null, Integer.valueOf(oy2Var.r));
                        my2 my2Var = oy2Var.l;
                        oy2Var.j(sticker, stickerPath, V, my2Var != null ? my2Var.D(false) : null, null, i31, q8bVar.E, q8bVar.getParentObject(), oy2Var.c0, 0);
                        q8bVar.setScaled(true);
                    } else if (view instanceof n8b) {
                        n8b n8bVar = (n8b) view;
                        TLRPC.Document sticker2 = n8bVar.getSticker();
                        my2 my2Var2 = oy2Var.l;
                        oy2Var.j(sticker2, null, null, my2Var2 != null ? my2Var2.D(false) : null, null, i31, false, n8bVar.getParentObject(), rtbVar, 0);
                        n8bVar.setScaled(true);
                        oy2Var.i = n8bVar.h;
                    } else if (view instanceof sy2) {
                        sy2 sy2Var = (sy2) view;
                        TLRPC.Document document2 = sy2Var.getDocument();
                        my2 my2Var3 = oy2Var.l;
                        oy2Var.j(document2, null, null, my2Var3 != null ? my2Var3.D(true) : null, sy2Var.getBotInlineResult(), i31, false, sy2Var.getBotInlineResult() != null ? sy2Var.getInlineBot() : sy2Var.getParentObject(), rtbVar, 0);
                        if (i31 != 1 || oy2Var.m) {
                            sy2Var.setScaled(true);
                        }
                    } else if (view instanceof h04) {
                        TLRPC.Document document3 = ((h04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            oy2Var.j(document3, null, s87.V(document3, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, rtbVar, 0);
                        }
                    } else if (view instanceof a44) {
                        om span = ((a44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = dm.e(oy2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            oy2Var.j(document, null, s87.V(document, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, rtbVar, 0);
                        }
                    } else {
                        if (!(view instanceof ukb)) {
                            return;
                        }
                        Drawable drawable2 = ((ukb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof dm ? ((dm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            oy2Var.j(document5, null, s87.V(document5, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, rtbVar, 0);
                        }
                    }
                    try {
                        oy2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    my2 my2Var4 = oy2Var.l;
                    if (my2Var4 != null) {
                        my2Var4.q();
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
                    ol.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i32).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                qn3 qn3Var = (qn3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i33 = this.b;
                g95 g95Var = (g95) this.e;
                ArrayList arrayList10 = qn3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - qn3Var.o0 >= 300) {
                    qn3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i34 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = qn3Var.b();
                    boolean z3 = qn3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i34) + i33) + 1;
                    yd3 yd3Var = qn3Var.j0;
                    if (yd3Var != null) {
                        yd3Var.c = (int) (z4 ? 45L : 200L);
                        yd3Var.d = (int) (z4 ? 80L : 200L);
                        yd3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    qn3Var.H0 = !z3;
                    g95Var.setRightTextMargin(16);
                    String M0 = of6.M0(qn3Var.H0 ? 2131745054 : 2131745055, null);
                    boolean z5 = qn3Var.H0;
                    zi ziVar = g95Var.b;
                    ziVar.c(M0, true, z5);
                    ziVar.setVisibility(0);
                    qn3Var.p0 = null;
                    View view2 = (View) g95Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i35 = (!qn3Var.H0 ? i33 + min2 : i34 + i33) + 1;
                        int i36 = 0;
                        while (true) {
                            if (i36 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i36);
                                if (RecyclerView.S(childAt) == i35) {
                                    qn3Var.p0 = childAt;
                                } else {
                                    i36++;
                                }
                            }
                        }
                    }
                    int i37 = i33 + min2;
                    int i38 = i37 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (qn3Var.H0) {
                        qn3Var.q(i38, max);
                        if (z4) {
                            ol.e3(new en3(qn3Var, i37, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            qn3Var.g(i37);
                        }
                    } else {
                        qn3Var.g(i37);
                        qn3Var.p(i38, max);
                    }
                    ui3 ui3Var = qn3Var.q0;
                    if (ui3Var != null) {
                        ol.r(ui3Var);
                    }
                    if (!z4) {
                        qn3Var.n0 = false;
                        return;
                    }
                    qn3Var.n0 = true;
                    ui3 ui3Var2 = new ui3(qn3Var, view2, b2);
                    qn3Var.q0 = ui3Var2;
                    ol.e3(ui3Var2, 400L);
                    return;
                }
                return;
            case 21:
                r2a r2aVar = (r2a) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = r2aVar.t0;
                if (i39 == r2aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    r2aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    r2aVar.x = messages_messages.next_rate;
                    r2aVar.E = str4;
                    yg7.s1(i40).i4(messages_messages.users, false);
                    yg7.s1(i40).b4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        r2aVar.y.add(new s87(i40, messages_messages.messages.get(i41), false, true));
                    }
                    al3 al3Var = r2aVar.V;
                    if (al3Var != null) {
                        al3Var.d(r2aVar.E0 > 0, true);
                    }
                    r2aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (lp3) this.d, (String) this.e, (byte[]) this.c);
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
                rl3 rl3Var = (rl3) this.e;
                String str5 = LaunchActivity.C1;
                ds7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (yg7.s1(launchActivity.P).C(bundle, rl3Var, null, null)) {
                    launchActivity.u0(new bw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ dt6(kc9 kc9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = kc9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ dt6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ dt6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ dt6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ dt6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
