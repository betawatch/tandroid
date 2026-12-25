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
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g27(int i, ArrayList arrayList, HashMap hashMap, cxc cxcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = cxcVar;
    }

    private final void a() {
        xi4 xi4Var = (xi4) this.c;
        ni4 ni4Var = (ni4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = xi4Var.k;
        int i2 = this.b;
        if (i2 == i && xi4Var.f && ni4Var != null) {
            ni4Var.run();
        }
        xi4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        lw4 lw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        cxc cxcVar = (cxc) this.d;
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
                    arrayList.add(Long.valueOf(im3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            lw4Var = new lw4(eVar, i, arrayList);
        } else {
            lw4Var = new lw4(eVar, i, null);
        }
        lw4Var.v2 = cxcVar;
        eVar.showDialog(lw4Var);
    }

    private final void c() {
        vf5 vf5Var = (vf5) this.c;
        lld lldVar = (lld) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (vf5Var.c(lldVar, i)) {
            vf5Var.f(str);
            return;
        }
        vf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        uf5 uf5Var = (uf5) this.c;
        lld lldVar = (lld) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        vf5 vf5Var = uf5Var.c;
        if (vf5Var.c(lldVar, this.b)) {
            c cVar = vf5Var.c;
            String str = vf5Var.b;
            x04 x04Var = vf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                k09.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                vf5Var.d(sb.toString());
                vf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                vf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(vf5Var.f, jSONObject.optString("id"))) {
                    vf5Var.e = true;
                    vf5Var.j = 0;
                    vf5Var.l = SystemClock.elapsedRealtime();
                    cn.r(vf5Var.o);
                    cn.r(x04Var);
                    cn.h3(x04Var, 15000L);
                    vf5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                vf5Var.d("received pong");
                vf5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!vf5Var.e) {
                vf5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    vf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = k09.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                vf5Var.d(p.toString());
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
                        vf5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long F1;
        yp5 yp5Var = (yp5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        yp5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            cn.g3(new tf5(yp5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = uo6.D0().S0(lowerCase, true, false);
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
                F1 = qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            TLRPC.User b2 = cq7.w1(yp5Var.x.a).b2(Long.valueOf(F1));
            if (!lvc.D(b2)) {
                String lowerCase2 = lvc.r(b2).toLowerCase();
                String S02 = uo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || hd9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || hd9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = lvc.p(b2);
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
        cn.g3(new tf5(yp5Var, i, arrayList2, b));
    }

    private final void f() {
        lr5 lr5Var = (lr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = lr5Var.T;
        ArrayList arrayList = lr5Var.U;
        if (this.b == lr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            lr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    lr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    lr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                lr5Var.f0 = messages_messages.next_rate;
                cq7.w1(i).p4(messages_messages.users, false);
                cq7.w1(i).i4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    qh7 qh7Var = new qh7(i, messages_messages.messages.get(i2), false, true);
                    qh7Var.Y5(str, true);
                    arrayList.add(qh7Var);
                }
                lr5Var.b0 = arrayList.size() >= lr5Var.c0;
                lr5Var.X();
            } else {
                lr5Var.b0 = true;
                lr5Var.c0 = arrayList.size();
            }
            lr5Var.O(true);
            if (isEmpty) {
                ((jea) lr5Var).i0.z0.g1(0, 0);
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
        ju1 ju1Var;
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
                i57 i57Var = (i57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    i57Var.f0[i5] = tL_messages_archivedStickers.count;
                    cq7.w1(i57Var.currentAccount).c4.edit().putInt(bxb.i(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    i57Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                cq7 cq7Var = (cq7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                cq7Var.L4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                i58 i58Var = cq7Var.getNotificationsController().k0;
                i58Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new g60((Object) i58Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    cq7Var.getMediaDataController().I1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        cq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    cq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                cq7Var.g1.k(user.id, userFull2);
                long j2 = user.id;
                jv6 jv6Var = cq7Var.b5;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) jv6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = lvc.q(userFull2);
                    if (!lvc.d(requirementToContact, q)) {
                        if (q == null) {
                            jv6Var.l(j2);
                        } else {
                            jv6Var.k(j2, q);
                        }
                        z = true;
                        cq7Var.o4.N(user.id);
                        zfb.v(cq7Var.currentAccount, false).N(userFull2);
                        cq7Var.m1.remove(Long.valueOf(user.id));
                        cq7Var.n1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + lvc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        cq7Var.p4(arrayList, false);
                        cq7Var.getMessagesStorage().q1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + lvc.p(userFull2.user))) {
                            i = 2;
                            cq7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            cq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            cq7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        v28 notificationCenter = cq7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            cq7Var.getNotificationCenter().k(v28.o3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) cq7Var.W.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    cq7Var.n5(null);
                                    cq7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    cq7Var.getNotificationCenter().k(3, new Object[0]);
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
                cq7Var.o4.N(user.id);
                zfb.v(cq7Var.currentAccount, false).N(userFull2);
                cq7Var.m1.remove(Long.valueOf(user.id));
                cq7Var.n1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + lvc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                cq7Var.p4(arrayList2, false);
                cq7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + lvc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    cq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                v28 notificationCenter2 = cq7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) cq7Var.W.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                cx5 cx5Var = (cx5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                bx5 bx5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) bs1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (cx5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                qg7 qg7Var = new qg7(r12, true, r12, bx5Var);
                                actionBarLayout.i0 = qg7Var;
                                qg7Var.L = true;
                                qg7 qg7Var2 = new qg7(1, true, r12, bx5Var);
                                actionBarLayout.j0 = qg7Var2;
                                qg7Var2.L = true;
                            }
                            ux1 ux1Var = cx5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) bx5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) bx5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, ux1Var.k(i14, r12));
                            }
                        }
                        ArrayList<h8c> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof h01) {
                            actionBarLayout.c(((h01) dialog2).O());
                        } else if (dialog2 instanceof o00) {
                            actionBarLayout.c(((o00) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (cx5Var.h != null) {
                                ux1 ux1Var2 = cx5Var.m;
                                if (ux1Var2 != null) {
                                    actionBarLayout.f0(ux1Var2);
                                }
                                cx5Var.h.run();
                            }
                            ux1 ux1Var3 = cx5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = ux1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(d7c.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = ux1Var3 != null ? ux1Var3.h(i15) : d7c.v0(null, i15, true);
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
                                    rk4.g(e, true);
                                    actionBarLayout.s0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.o0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof h01) {
                            actionBarLayout.a(((h01) dialog3).O());
                        } else if (dialog3 instanceof o00) {
                            actionBarLayout.a(((o00) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!cx5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (cx5Var.d) {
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
                        ox1 ox1Var = cx5Var.j;
                        if (ox1Var != null) {
                            ox1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = d7c.a;
                    d7c.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    ox1 ox1Var2 = cx5Var.i;
                    if (ox1Var2 != null) {
                        ox1Var2.run();
                    }
                    rx1 rx1Var = cx5Var.k;
                    actionBarLayout.k0 = rx1Var;
                    if (rx1Var != null) {
                        ux1 ux1Var4 = rx1Var.a;
                        ux1Var4.B.E0.invalidate();
                        ux1Var4.o.K = 0.0f;
                        ux1Var4.p.K = 0.0f;
                        ux1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, cx5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(cx5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                dw dwVar = (dw) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = (TLMethod_channels_joinChannel) this.e;
                dwVar.a(0, false);
                el.c0(i20, tL_error2, null, tLMethod_channels_joinChannel, Boolean.TRUE);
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
                dq6 dq6Var = (dq6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = dq6Var.f;
                if (i22 == dq6Var.s) {
                    dq6Var.w = false;
                    dq6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    jj0 jj0Var = dq6Var.n;
                    if (jj0Var != null) {
                        jj0Var.b();
                    }
                    dq6Var.f();
                    return;
                }
                return;
            case 6:
                cn.g3(new z47(this.c, this.e, (Object) qs7.a0(this.b).k0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                cn.g3(new z47((Object) qs7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                ly0 ly0Var = (ly0) this.c;
                int i23 = this.b;
                gy0 gy0Var = (gy0) this.d;
                iy0 iy0Var = (iy0) this.e;
                epa.B(ly0Var.Q).q0(cpa.g(yuc.h(ly0Var.Q).f(), ly0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    ly0.t(i23, gy0Var, iy0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 9:
                ec1 ec1Var = (ec1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    cq7.w1(i24).p4(tL_users_userFull.users, false);
                    cq7.w1(i24).i4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                t6d.m(user2, false, userFull3 != null && userFull3.video_calls_available, ec1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                wx1 wx1Var = (wx1) this.c;
                wx1Var.getNotificationCenter().k(59, Long.valueOf(wx1Var.p6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(wx1Var.k5));
                wx1Var.T3 = null;
                return;
            case 12:
                wx1 wx1Var2 = (wx1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                wx1 wx1Var3 = (wx1) this.e;
                wx1Var2.getClass();
                if (zArr[0] || i25 != wx1Var2.xd || !wx1Var2.Y3 || wx1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                cn.h3(new fq1(wx1Var2, (byte) 26), 200L);
                wx1Var2.presentFragment(wx1Var3);
                if (!wx1Var2.d8() || wx1Var3.hideKeyboardOnShow() || (ju1Var = wx1Var3.e0) == null || ju1Var.getEditField() == null) {
                    return;
                }
                wx1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                wx1 wx1Var4 = (wx1) this.c;
                qs7 qs7Var = (qs7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    qs7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    qs7Var.p(e3, true);
                }
                wx1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                h62 h62Var = (h62) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                l62 l62Var = h62Var.n;
                ew ewVar = l62Var.O;
                if (i27 == h62Var.h) {
                    if (i27 != -1) {
                        zn9 adapter = ewVar.getAdapter();
                        h62 h62Var2 = l62Var.U;
                        if (adapter != h62Var2) {
                            ewVar.setAdapter(h62Var2);
                        }
                    }
                    h62Var.d = arrayList7;
                    h62Var.e = arrayList8;
                    h62Var.f();
                    return;
                }
                return;
            case 15:
                s92 s92Var = (s92) this.c;
                r92 r92Var = (r92) this.d;
                l17 l17Var = (l17) this.e;
                int i28 = this.b;
                t92 t92Var = s92Var.T;
                ValueAnimator valueAnimator = t92Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                t92Var.b0 = null;
                s92Var.K = 0.0f;
                s92Var.f(r92Var, l17Var, i28);
                s92Var.j();
                s92Var.i(t92Var.h0, false);
                return;
            case 16:
                el.D(((d76) this.c).e, (z6c) this.d, new ri(this.b, (pg2) this.e, b));
                return;
            case 17:
                h03 h03Var = (h03) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = h03Var.M;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    h03Var.getMessagesController().p4(privacyrules.users, false);
                    h03Var.getMessagesController().i4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            h03Var.N = privacyrules.rules;
                            break;
                        case 1:
                            h03Var.O = privacyrules.rules;
                            break;
                        case 2:
                            h03Var.P = privacyrules.rules;
                            break;
                        case 3:
                            h03Var.Q = privacyrules.rules;
                            break;
                        case 4:
                            h03Var.R = privacyrules.rules;
                            break;
                        case 5:
                            h03Var.U = privacyrules.rules;
                            break;
                        case 6:
                            h03Var.V = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            h03Var.W = privacyrules.rules;
                            break;
                        case 8:
                            h03Var.X = privacyrules.rules;
                            break;
                        case 9:
                            h03Var.S = privacyrules.rules;
                            break;
                        case 11:
                            h03Var.Y = privacyrules.rules;
                            break;
                        case 12:
                            h03Var.Z = privacyrules.rules;
                            break;
                        case 13:
                            h03Var.a0 = privacyrules.rules;
                            break;
                        case 14:
                            h03Var.T = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                h03Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                n13 n13Var = (n13) this.c;
                un9 un9Var = (un9) this.d;
                int i30 = this.b;
                z6c z6cVar = (z6c) this.e;
                if (n13Var.j != null) {
                    un9Var.setOnItemClickListener((in9) null);
                    un9Var.requestDisallowInterceptTouchEvent(true);
                    n13Var.j = null;
                    n13Var.m(cn.X(un9Var.getContext()));
                    n13Var.i = false;
                    View view = n13Var.h;
                    if (view instanceof nlb) {
                        nlb nlbVar = (nlb) view;
                        TLRPC.Document sticker = nlbVar.getSticker();
                        xoa stickerPath = nlbVar.getStickerPath();
                        String W = qh7.W(nlbVar.getSticker(), null, Integer.valueOf(n13Var.r));
                        l13 l13Var = n13Var.l;
                        n13Var.j(sticker, stickerPath, W, l13Var != null ? l13Var.I(false) : null, null, i30, nlbVar.H, nlbVar.getParentObject(), n13Var.c0, 0);
                        nlbVar.setScaled(true);
                    } else if (view instanceof klb) {
                        klb klbVar = (klb) view;
                        TLRPC.Document sticker2 = klbVar.getSticker();
                        l13 l13Var2 = n13Var.l;
                        n13Var.j(sticker2, null, null, l13Var2 != null ? l13Var2.I(false) : null, null, i30, false, klbVar.getParentObject(), z6cVar, 0);
                        klbVar.setScaled(true);
                        n13Var.i = klbVar.h;
                    } else if (view instanceof r13) {
                        r13 r13Var = (r13) view;
                        TLRPC.Document document2 = r13Var.getDocument();
                        l13 l13Var3 = n13Var.l;
                        n13Var.j(document2, null, null, l13Var3 != null ? l13Var3.I(true) : null, r13Var.getBotInlineResult(), i30, false, r13Var.getBotInlineResult() != null ? r13Var.getInlineBot() : r13Var.getParentObject(), z6cVar, 0);
                        if (i30 != 1 || n13Var.m) {
                            r13Var.setScaled(true);
                        }
                    } else if (view instanceof f54) {
                        TLRPC.Document document3 = ((f54) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            n13Var.j(document3, null, qh7.W(document3, null, Integer.valueOf(n13Var.r)), null, null, i30, false, null, z6cVar, 0);
                        }
                    } else if (view instanceof w84) {
                        co span = ((w84) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = rn.e(n13Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            n13Var.j(document, null, qh7.W(document, null, Integer.valueOf(n13Var.r)), null, null, i30, false, null, z6cVar, 0);
                        }
                    } else {
                        if (!(view instanceof byb)) {
                            return;
                        }
                        Drawable drawable2 = ((byb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof rn ? ((rn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            n13Var.j(document5, null, qh7.W(document5, null, Integer.valueOf(n13Var.r)), null, null, i30, false, null, z6cVar, 0);
                        }
                    }
                    try {
                        n13Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    l13 l13Var4 = n13Var.l;
                    if (l13Var4 != null) {
                        l13Var4.v();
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
                    cn.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                cs3 cs3Var = (cs3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                rh5 rh5Var = (rh5) this.e;
                ArrayList arrayList10 = cs3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - cs3Var.r0 >= 300) {
                    cs3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = cs3Var.b();
                    boolean z3 = cs3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    rh3 rh3Var = cs3Var.m0;
                    if (rh3Var != null) {
                        rh3Var.c = (int) (z4 ? 45L : 200L);
                        rh3Var.d = (int) (z4 ? 80L : 200L);
                        rh3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    cs3Var.K0 = !z3;
                    rh5Var.setRightTextMargin(16);
                    String M0 = uo6.M0(cs3Var.K0 ? 2131744895 : 2131744896, null);
                    boolean z5 = cs3Var.K0;
                    nk nkVar = rh5Var.b;
                    nkVar.c(M0, true, z5);
                    nkVar.setVisibility(0);
                    cs3Var.s0 = null;
                    View view2 = (View) rh5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!cs3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    cs3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (cs3Var.K0) {
                        cs3Var.q(i37, max);
                        if (z4) {
                            cn.h3(new l53(cs3Var, i36, b2), 350L);
                        } else {
                            cs3Var.g(i36);
                        }
                    } else {
                        cs3Var.g(i36);
                        cs3Var.p(i37, max);
                    }
                    bk3 bk3Var = cs3Var.t0;
                    if (bk3Var != null) {
                        cn.r(bk3Var);
                    }
                    if (!z4) {
                        cs3Var.q0 = false;
                        return;
                    }
                    cs3Var.q0 = true;
                    bk3 bk3Var2 = new bk3(cs3Var, view2, (byte) 10);
                    cs3Var.t0 = bk3Var2;
                    cn.h3(bk3Var2, 400L);
                    return;
                }
                return;
            case 21:
                lea leaVar = (lea) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = leaVar.w0;
                if (i38 == leaVar.h0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    leaVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    leaVar.x = messages_messages.next_rate;
                    leaVar.H = str4;
                    cq7.w1(i39).p4(messages_messages.users, false);
                    cq7.w1(i39).i4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        leaVar.y.add(new qh7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    np3 np3Var = leaVar.Y;
                    if (np3Var != null) {
                        np3Var.d(leaVar.H0 > 0, true);
                    }
                    leaVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (cu3) this.d, (String) this.e, (byte[]) this.c);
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
                eq3 eq3Var = (eq3) this.e;
                String str5 = LaunchActivity.I1;
                v28.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (cq7.w1(launchActivity.S).C(bundle, eq3Var, null, null)) {
                    launchActivity.v0(new wx1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ g27(tn9 tn9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = tn9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ g27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ g27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ g27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ g27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
