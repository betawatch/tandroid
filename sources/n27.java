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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n27(int i, ArrayList arrayList, HashMap hashMap, qhe qheVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = qheVar;
    }

    private final void a() {
        si4 si4Var = (si4) this.c;
        ii4 ii4Var = (ii4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = si4Var.k;
        int i2 = this.b;
        if (i2 == i && si4Var.f && ii4Var != null) {
            ii4Var.run();
        }
        si4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        hw4 hw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        qhe qheVar = (qhe) this.d;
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
                    arrayList.add(Long.valueOf(dm3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            hw4Var = new hw4(eVar, i, arrayList);
        } else {
            hw4Var = new hw4(eVar, i, null);
        }
        hw4Var.v2 = qheVar;
        eVar.showDialog(hw4Var);
    }

    private final void c() {
        rf5 rf5Var = (rf5) this.c;
        z5f z5fVar = (z5f) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (rf5Var.c(z5fVar, i)) {
            rf5Var.f(str);
            return;
        }
        rf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        qf5 qf5Var = (qf5) this.c;
        z5f z5fVar = (z5f) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        rf5 rf5Var = qf5Var.c;
        if (rf5Var.c(z5fVar, this.b)) {
            c cVar = rf5Var.c;
            String str = rf5Var.b;
            u04 u04Var = rf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                g19.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                rf5Var.d(sb.toString());
                rf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                rf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(rf5Var.f, jSONObject.optString("id"))) {
                    rf5Var.e = true;
                    rf5Var.j = 0;
                    rf5Var.l = SystemClock.elapsedRealtime();
                    an.r(rf5Var.o);
                    an.r(u04Var);
                    an.i3(u04Var, 15000L);
                    rf5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                rf5Var.d("received pong");
                rf5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!rf5Var.e) {
                rf5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    rf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = g19.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                rf5Var.d(p.toString());
                if (!"transactions".equals(optString2)) {
                    cVar.a0(jSONObject);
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
                        cVar.a0(jSONObject2);
                    } catch (JSONException unused) {
                        rf5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long F1;
        tp5 tp5Var = (tp5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        tp5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            an.h3(new pf5(tp5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = qo6.D0().S0(lowerCase, true, false);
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
                F1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                F1 = vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            TLRPC.User b2 = kq7.w1(tp5Var.x.a).b2(Long.valueOf(F1));
            if (!zfe.D(b2)) {
                String lowerCase2 = zfe.r(b2).toLowerCase();
                String S02 = qo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || de9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || de9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = zfe.p(b2);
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
            z = true;
            z2 = 0;
        }
        an.h3(new pf5(tp5Var, i, arrayList2, b));
    }

    private final void f() {
        gr5 gr5Var = (gr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = gr5Var.T;
        ArrayList arrayList = gr5Var.U;
        if (this.b == gr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            gr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    gr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    gr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                gr5Var.f0 = messages_messages.next_rate;
                kq7.w1(i).q4(messages_messages.users, false);
                kq7.w1(i).j4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    vh7 vh7Var = new vh7(i, messages_messages.messages.get(i2), false, true);
                    vh7Var.Y5(str, true);
                    arrayList.add(vh7Var);
                }
                gr5Var.b0 = arrayList.size() >= gr5Var.c0;
                gr5Var.X();
            } else {
                gr5Var.b0 = true;
                gr5Var.c0 = arrayList.size();
            }
            gr5Var.O(true);
            if (isEmpty) {
                ((bfa) gr5Var).i0.z0.g1(0, 0);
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
        eu1 eu1Var;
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
                q57 q57Var = (q57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    vkc vkcVar = (vkc) tLObject;
                    q57Var.f0[i5] = vkcVar.count;
                    kq7.w1(q57Var.currentAccount).c4.edit().putInt(ayb.i(i5, "archivedStickersCount"), vkcVar.count).commit();
                    q57Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                kq7 kq7Var = (kq7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                kq7Var.M4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                r58 r58Var = kq7Var.getNotificationsController().k0;
                r58Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new e60((Object) r58Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    kq7Var.getMediaDataController().I1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        kq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    kq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                kq7Var.g1.k(user.id, userFull2);
                long j2 = user.id;
                fv6 fv6Var = kq7Var.b5;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) fv6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = zfe.q(userFull2);
                    if (!zfe.d(requirementToContact, q)) {
                        if (q == null) {
                            fv6Var.l(j2);
                        } else {
                            fv6Var.k(j2, q);
                        }
                        z = true;
                        kq7Var.o4.O(user.id);
                        sgb.v(kq7Var.currentAccount, false).N(userFull2);
                        kq7Var.m1.remove(Long.valueOf(user.id));
                        kq7Var.n1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + zfe.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        kq7Var.q4(arrayList, false);
                        kq7Var.getMessagesStorage().r1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + zfe.p(userFull2.user))) {
                            i = 2;
                            kq7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            kq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            kq7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        e38 notificationCenter = kq7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            kq7Var.getNotificationCenter().k(e38.o3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) kq7Var.W.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    kq7Var.o5(null);
                                    kq7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    kq7Var.getNotificationCenter().k(3, new Object[0]);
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
                kq7Var.o4.O(user.id);
                sgb.v(kq7Var.currentAccount, false).N(userFull2);
                kq7Var.m1.remove(Long.valueOf(user.id));
                kq7Var.n1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + zfe.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                kq7Var.q4(arrayList2, false);
                kq7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + zfe.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    kq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                e38 notificationCenter2 = kq7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) kq7Var.W.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                xw5 xw5Var = (xw5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                ww5 ww5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) xr1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (xw5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                vg7 vg7Var = new vg7(r12, true, r12, ww5Var);
                                actionBarLayout.i0 = vg7Var;
                                vg7Var.L = true;
                                vg7 vg7Var2 = new vg7(1, true, r12, ww5Var);
                                actionBarLayout.j0 = vg7Var2;
                                vg7Var2.L = true;
                            }
                            px1 px1Var = xw5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) ww5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) ww5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, px1Var.k(i14, r12));
                            }
                        }
                        ArrayList<ssd> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof d01) {
                            actionBarLayout.c(((d01) dialog2).N());
                        } else if (dialog2 instanceof m00) {
                            actionBarLayout.c(((m00) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (xw5Var.h != null) {
                                px1 px1Var2 = xw5Var.m;
                                if (px1Var2 != null) {
                                    actionBarLayout.f0(px1Var2);
                                }
                                xw5Var.h.run();
                            }
                            px1 px1Var3 = xw5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = px1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(ord.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = px1Var3 != null ? px1Var3.h(i15) : ord.v0(null, i15, true);
                                            int i16 = actionBarLayout.o0[i15];
                                            if (h != i16 && ActionBarLayout.x(i15, i16, h)) {
                                                int[] iArr5 = actionBarLayout.p0;
                                                int i17 = actionBarLayout.s0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.q0[i17] = actionBarLayout.o0[i15];
                                                actionBarLayout.r0[i17] = h;
                                                actionBarLayout.s0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Throwable th) {
                                        actionBarLayout.o0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    actionBarLayout.s0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.o0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof d01) {
                            actionBarLayout.a(((d01) dialog3).N());
                        } else if (dialog3 instanceof m00) {
                            actionBarLayout.a(((m00) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!xw5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (xw5Var.d) {
                        actionBarLayout.setThemeAnimationValue(1.0f);
                        actionBarLayout.l0.clear();
                        actionBarLayout.f0.clear();
                        actionBarLayout.g0.clear();
                        actionBarLayout.n0.clear();
                        actionBarLayout.s0 = 0;
                        actionBarLayout.t0 = null;
                        actionBarLayout.o0 = null;
                        actionBarLayout.m0 = null;
                        actionBarLayout.k0 = null;
                        jx1 jx1Var = xw5Var.j;
                        if (jx1Var != null) {
                            jx1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = ord.a;
                    ord.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    jx1 jx1Var2 = xw5Var.i;
                    if (jx1Var2 != null) {
                        jx1Var2.run();
                    }
                    mx1 mx1Var = xw5Var.k;
                    actionBarLayout.k0 = mx1Var;
                    if (mx1Var != null) {
                        px1 px1Var4 = mx1Var.a;
                        px1Var4.B.E0.invalidate();
                        px1Var4.o.K = 0.0f;
                        px1Var4.p.K = 0.0f;
                        px1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, xw5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(xw5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                bw bwVar = (bw) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                zyc zycVar = (zyc) this.e;
                bwVar.a(0, false);
                dl.c0(i20, tL_error2, null, zycVar, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == oVar.b1) {
                    oVar.b0(true);
                    oVar.I = arrayList3;
                    oVar.J = str2;
                    oVar.y0[0].c.H.clear();
                    oVar.y0[0].b.n1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                zp6 zp6Var = (zp6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = zp6Var.f;
                if (i22 == zp6Var.s) {
                    zp6Var.w = false;
                    zp6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    gj0 gj0Var = zp6Var.n;
                    if (gj0Var != null) {
                        gj0Var.b();
                    }
                    zp6Var.f();
                    return;
                }
                return;
            case 6:
                an.h3(new h57(this.c, this.e, (Object) at7.b0(this.b).l0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                an.h3(new h57((Object) at7.b0(this.b).l0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                hy0 hy0Var = (hy0) this.c;
                int i23 = this.b;
                cy0 cy0Var = (cy0) this.d;
                ey0 ey0Var = (ey0) this.e;
                wpa.B(hy0Var.Q).q0(upa.g(mfe.h(hy0Var.Q).f(), hy0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    hy0.t(i23, cy0Var, ey0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 9:
                ac1 ac1Var = (ac1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof mqc) {
                    mqc mqcVar = (mqc) tLObject2;
                    kq7.w1(i24).q4(mqcVar.users, false);
                    kq7.w1(i24).j4(mqcVar.chats, false);
                    userFull = mqcVar.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                lre.m(user2, false, userFull3 != null && userFull3.video_calls_available, ac1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                rx1 rx1Var = (rx1) this.c;
                rx1Var.getNotificationCenter().k(59, Long.valueOf(rx1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(rx1Var.l5));
                rx1Var.T3 = null;
                return;
            case 12:
                rx1 rx1Var2 = (rx1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                rx1 rx1Var3 = (rx1) this.e;
                rx1Var2.getClass();
                if (zArr[0] || i25 != rx1Var2.yd || !rx1Var2.Y3 || rx1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                an.i3(new bq1(rx1Var2, (byte) 26), 200L);
                rx1Var2.presentFragment(rx1Var3);
                if (!rx1Var2.g8() || rx1Var3.hideKeyboardOnShow() || (eu1Var = rx1Var3.e0) == null || eu1Var.getEditField() == null) {
                    return;
                }
                rx1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                rx1 rx1Var4 = (rx1) this.c;
                at7 at7Var = (at7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    at7Var.W(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    at7Var.p(e3, true);
                }
                rx1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                c62 c62Var = (c62) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                g62 g62Var = c62Var.n;
                cw cwVar = g62Var.O;
                if (i27 == c62Var.h) {
                    if (i27 != -1) {
                        to9 adapter = cwVar.getAdapter();
                        c62 c62Var2 = g62Var.U;
                        if (adapter != c62Var2) {
                            cwVar.setAdapter(c62Var2);
                        }
                    }
                    c62Var.d = arrayList7;
                    c62Var.e = arrayList8;
                    c62Var.f();
                    return;
                }
                return;
            case 15:
                n92 n92Var = (n92) this.c;
                m92 m92Var = (m92) this.d;
                t17 t17Var = (t17) this.e;
                int i28 = this.b;
                o92 o92Var = n92Var.T;
                ValueAnimator valueAnimator = o92Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                o92Var.b0 = null;
                n92Var.K = 0.0f;
                n92Var.f(m92Var, t17Var, i28);
                n92Var.j();
                n92Var.i(o92Var.h0, false);
                return;
            case 16:
                dl.D(((y66) this.c).e, (krd) this.d, new qi(this.b, (ig2) this.e, b));
                return;
            case 17:
                b03 b03Var = (b03) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = b03Var.M;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    b03Var.getMessagesController().q4(privacyrules.users, false);
                    b03Var.getMessagesController().j4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            b03Var.N = privacyrules.rules;
                            break;
                        case 1:
                            b03Var.O = privacyrules.rules;
                            break;
                        case 2:
                            b03Var.P = privacyrules.rules;
                            break;
                        case 3:
                            b03Var.Q = privacyrules.rules;
                            break;
                        case 4:
                            b03Var.R = privacyrules.rules;
                            break;
                        case 5:
                            b03Var.U = privacyrules.rules;
                            break;
                        case 6:
                            b03Var.V = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            b03Var.W = privacyrules.rules;
                            break;
                        case 8:
                            b03Var.X = privacyrules.rules;
                            break;
                        case 9:
                            b03Var.S = privacyrules.rules;
                            break;
                        case 11:
                            b03Var.Y = privacyrules.rules;
                            break;
                        case 12:
                            b03Var.Z = privacyrules.rules;
                            break;
                        case 13:
                            b03Var.a0 = privacyrules.rules;
                            break;
                        case 14:
                            b03Var.T = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                b03Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                h13 h13Var = (h13) this.c;
                oo9 oo9Var = (oo9) this.d;
                int i30 = this.b;
                krd krdVar = (krd) this.e;
                if (h13Var.j != null) {
                    oo9Var.setOnItemClickListener((co9) null);
                    oo9Var.requestDisallowInterceptTouchEvent(true);
                    h13Var.j = null;
                    h13Var.m(an.X(oo9Var.getContext()));
                    h13Var.i = false;
                    View view = h13Var.h;
                    if (view instanceof fmb) {
                        fmb fmbVar = (fmb) view;
                        TLRPC.Document sticker = fmbVar.getSticker();
                        ppa stickerPath = fmbVar.getStickerPath();
                        String W = vh7.W(fmbVar.getSticker(), null, Integer.valueOf(h13Var.r));
                        f13 f13Var = h13Var.l;
                        h13Var.j(sticker, stickerPath, W, f13Var != null ? f13Var.J(false) : null, null, i30, fmbVar.H, fmbVar.getParentObject(), h13Var.c0, 0);
                        fmbVar.setScaled(true);
                    } else if (view instanceof cmb) {
                        cmb cmbVar = (cmb) view;
                        TLRPC.Document sticker2 = cmbVar.getSticker();
                        f13 f13Var2 = h13Var.l;
                        h13Var.j(sticker2, null, null, f13Var2 != null ? f13Var2.J(false) : null, null, i30, false, cmbVar.getParentObject(), krdVar, 0);
                        cmbVar.setScaled(true);
                        h13Var.i = cmbVar.h;
                    } else if (view instanceof l13) {
                        l13 l13Var = (l13) view;
                        TLRPC.Document document2 = l13Var.getDocument();
                        f13 f13Var3 = h13Var.l;
                        h13Var.j(document2, null, null, f13Var3 != null ? f13Var3.J(true) : null, l13Var.getBotInlineResult(), i30, false, l13Var.getBotInlineResult() != null ? l13Var.getInlineBot() : l13Var.getParentObject(), krdVar, 0);
                        if (i30 != 1 || h13Var.m) {
                            l13Var.setScaled(true);
                        }
                    } else if (view instanceof b54) {
                        TLRPC.Document document3 = ((b54) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            h13Var.j(document3, null, vh7.W(document3, null, Integer.valueOf(h13Var.r)), null, null, i30, false, null, krdVar, 0);
                        }
                    } else if (view instanceof s84) {
                        ao span = ((s84) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = pn.e(h13Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            h13Var.j(document, null, vh7.W(document, null, Integer.valueOf(h13Var.r)), null, null, i30, false, null, krdVar, 0);
                        }
                    } else {
                        if (!(view instanceof bzb)) {
                            return;
                        }
                        Drawable drawable2 = ((bzb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof pn ? ((pn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            h13Var.j(document5, null, vh7.W(document5, null, Integer.valueOf(h13Var.r)), null, null, i30, false, null, krdVar, 0);
                        }
                    }
                    try {
                        h13Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    f13 f13Var4 = h13Var.l;
                    if (f13Var4 != null) {
                        f13Var4.w();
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
                    an.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                yr3 yr3Var = (yr3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                mh5 mh5Var = (mh5) this.e;
                ArrayList arrayList10 = yr3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - yr3Var.r0 >= 300) {
                    yr3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = yr3Var.b();
                    boolean z3 = yr3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    lh3 lh3Var = yr3Var.m0;
                    if (lh3Var != null) {
                        lh3Var.c = (int) (z4 ? 45L : 200L);
                        lh3Var.d = (int) (z4 ? 80L : 200L);
                        lh3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    yr3Var.K0 = !z3;
                    mh5Var.setRightTextMargin(16);
                    String M0 = qo6.M0(yr3Var.K0 ? 2131744895 : 2131744896, null);
                    boolean z5 = yr3Var.K0;
                    mk mkVar = mh5Var.b;
                    mkVar.c(M0, true, z5);
                    mkVar.setVisibility(0);
                    yr3Var.s0 = null;
                    View view2 = (View) mh5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!yr3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    yr3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (yr3Var.K0) {
                        yr3Var.q(i37, max);
                        if (z4) {
                            an.i3(new f53(yr3Var, i36, b2), 350L);
                        } else {
                            yr3Var.g(i36);
                        }
                    } else {
                        yr3Var.g(i36);
                        yr3Var.p(i37, max);
                    }
                    uj3 uj3Var = yr3Var.t0;
                    if (uj3Var != null) {
                        an.r(uj3Var);
                    }
                    if (!z4) {
                        yr3Var.q0 = false;
                        return;
                    }
                    yr3Var.q0 = true;
                    uj3 uj3Var2 = new uj3(yr3Var, view2, (byte) 10);
                    yr3Var.t0 = uj3Var2;
                    an.i3(uj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                yr3 yr3Var2 = (yr3) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = yr3Var2.w0;
                if (i38 == yr3Var2.h0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    yr3Var2.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    yr3Var2.x = messages_messages.next_rate;
                    yr3Var2.H = str4;
                    kq7.w1(i39).q4(messages_messages.users, false);
                    kq7.w1(i39).j4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        yr3Var2.y.add(new vh7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    ip3 ip3Var = yr3Var2.Y;
                    if (ip3Var != null) {
                        ip3Var.d(yr3Var2.H0 > 0, true);
                    }
                    yr3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (yt3) this.d, (String) this.e, (byte[]) this.c);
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
                zp3 zp3Var = (zp3) this.e;
                String str5 = LaunchActivity.I1;
                e38.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (kq7.w1(launchActivity.S).C(bundle, zp3Var, null, null)) {
                    launchActivity.v0(new rx1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ n27(no9 no9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = no9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ n27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ n27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ n27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ n27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
