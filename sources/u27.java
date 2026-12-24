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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u27(int i, ArrayList arrayList, HashMap hashMap, kyc kycVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = kycVar;
    }

    private final void a() {
        zi4 zi4Var = (zi4) this.c;
        pi4 pi4Var = (pi4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = zi4Var.k;
        int i2 = this.b;
        if (i2 == i && zi4Var.f && pi4Var != null) {
            pi4Var.run();
        }
        zi4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        nw4 nw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        kyc kycVar = (kyc) this.d;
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
                    arrayList.add(Long.valueOf(km3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            nw4Var = new nw4(eVar, i, arrayList);
        } else {
            nw4Var = new nw4(eVar, i, null);
        }
        nw4Var.v2 = kycVar;
        eVar.showDialog(nw4Var);
    }

    private final void c() {
        zf5 zf5Var = (zf5) this.c;
        tmd tmdVar = (tmd) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (zf5Var.c(tmdVar, i)) {
            zf5Var.f(str);
            return;
        }
        zf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        yf5 yf5Var = (yf5) this.c;
        tmd tmdVar = (tmd) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        zf5 zf5Var = yf5Var.c;
        if (zf5Var.c(tmdVar, this.b)) {
            c cVar = zf5Var.c;
            String str = zf5Var.b;
            z04 z04Var = zf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                j19.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                zf5Var.d(sb.toString());
                zf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                zf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(zf5Var.f, jSONObject.optString("id"))) {
                    zf5Var.e = true;
                    zf5Var.j = 0;
                    zf5Var.l = SystemClock.elapsedRealtime();
                    cn.r(zf5Var.o);
                    cn.r(z04Var);
                    cn.h3(z04Var, 15000L);
                    zf5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                zf5Var.d("received pong");
                zf5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!zf5Var.e) {
                zf5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    zf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = j19.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                zf5Var.d(p.toString());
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
                        zf5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long F1;
        cq5 cq5Var = (cq5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        cq5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            cn.g3(new xf5(cq5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = xo6.D0().S0(lowerCase, true, false);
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
                F1 = fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            TLRPC.User a2 = pq7.v1(cq5Var.x.a).a2(Long.valueOf(F1));
            if (!uwc.D(a2)) {
                String lowerCase2 = uwc.r(a2).toLowerCase();
                String S02 = xo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || dg9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dg9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = uwc.p(a2);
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
        cn.g3(new xf5(cq5Var, i, arrayList2, b));
    }

    private final void f() {
        pr5 pr5Var = (pr5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = pr5Var.T;
        ArrayList arrayList = pr5Var.U;
        if (this.b == pr5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            pr5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    pr5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    pr5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                pr5Var.f0 = messages_messages.next_rate;
                pq7.v1(i).o4(messages_messages.users, false);
                pq7.v1(i).h4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    fi7 fi7Var = new fi7(i, messages_messages.messages.get(i2), false, true);
                    fi7Var.Y5(str, true);
                    arrayList.add(fi7Var);
                }
                pr5Var.b0 = arrayList.size() >= pr5Var.c0;
                pr5Var.X();
            } else {
                pr5Var.b0 = true;
                pr5Var.c0 = arrayList.size();
            }
            pr5Var.O(true);
            if (isEmpty) {
                ((jfa) pr5Var).i0.z0.g1(0, 0);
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
        lu1 lu1Var;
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
                x57 x57Var = (x57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    x57Var.f0[i5] = tL_messages_archivedStickers.count;
                    pq7.v1(x57Var.currentAccount).c4.edit().putInt(dg9.m(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    x57Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                pq7 pq7Var = (pq7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                pq7Var.K4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                w58 w58Var = pq7Var.getNotificationsController().k0;
                w58Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new g60((Object) w58Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    pq7Var.getMediaDataController().I1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        pq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    pq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                pq7Var.g1.k(user.id, userFull2);
                long j2 = user.id;
                mv6 mv6Var = pq7Var.b5;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) mv6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = uwc.q(userFull2);
                    if (!uwc.d(requirementToContact, q)) {
                        if (q == null) {
                            mv6Var.l(j2);
                        } else {
                            mv6Var.k(j2, q);
                        }
                        z = true;
                        pq7Var.o4.N(user.id);
                        ygb.v(pq7Var.currentAccount, false).N(userFull2);
                        pq7Var.m1.remove(Long.valueOf(user.id));
                        pq7Var.n1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + uwc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        pq7Var.o4(arrayList, false);
                        pq7Var.getMessagesStorage().q1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + uwc.p(userFull2.user))) {
                            i = 2;
                            pq7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            pq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            pq7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        j38 notificationCenter = pq7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            pq7Var.getNotificationCenter().k(j38.o3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) pq7Var.W.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    pq7Var.m5(null);
                                    pq7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    pq7Var.getNotificationCenter().k(3, new Object[0]);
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
                pq7Var.o4.N(user.id);
                ygb.v(pq7Var.currentAccount, false).N(userFull2);
                pq7Var.m1.remove(Long.valueOf(user.id));
                pq7Var.n1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + uwc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                pq7Var.o4(arrayList2, false);
                pq7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + uwc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    pq7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                j38 notificationCenter2 = pq7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) pq7Var.W.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                gx5 gx5Var = (gx5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                fx5 fx5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) ds1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (gx5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                fh7 fh7Var = new fh7(r12, true, r12, fx5Var);
                                actionBarLayout.i0 = fh7Var;
                                fh7Var.L = true;
                                fh7 fh7Var2 = new fh7(1, true, r12, fx5Var);
                                actionBarLayout.j0 = fh7Var2;
                                fh7Var2.L = true;
                            }
                            wx1 wx1Var = gx5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) fx5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) fx5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, wx1Var.k(i14, r12));
                            }
                        }
                        ArrayList<p9c> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof i01) {
                            actionBarLayout.c(((i01) dialog2).O());
                        } else if (dialog2 instanceof o00) {
                            actionBarLayout.c(((o00) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (gx5Var.h != null) {
                                wx1 wx1Var2 = gx5Var.m;
                                if (wx1Var2 != null) {
                                    actionBarLayout.f0(wx1Var2);
                                }
                                gx5Var.h.run();
                            }
                            wx1 wx1Var3 = gx5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = wx1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(l8c.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = wx1Var3 != null ? wx1Var3.h(i15) : l8c.v0(null, i15, true);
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
                                    tk4.g(e, true);
                                    actionBarLayout.s0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.o0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof i01) {
                            actionBarLayout.a(((i01) dialog3).O());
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
                    if (!gx5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (gx5Var.d) {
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
                        qx1 qx1Var = gx5Var.j;
                        if (qx1Var != null) {
                            qx1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = l8c.a;
                    l8c.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    qx1 qx1Var2 = gx5Var.i;
                    if (qx1Var2 != null) {
                        qx1Var2.run();
                    }
                    tx1 tx1Var = gx5Var.k;
                    actionBarLayout.k0 = tx1Var;
                    if (tx1Var != null) {
                        wx1 wx1Var4 = tx1Var.a;
                        wx1Var4.B.E0.invalidate();
                        wx1Var4.o.K = 0.0f;
                        wx1Var4.p.K = 0.0f;
                        wx1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, gx5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(gx5Var.l);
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
                gq6 gq6Var = (gq6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = gq6Var.f;
                if (i22 == gq6Var.s) {
                    gq6Var.w = false;
                    gq6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    jj0 jj0Var = gq6Var.n;
                    if (jj0Var != null) {
                        jj0Var.b();
                    }
                    gq6Var.f();
                    return;
                }
                return;
            case 6:
                cn.g3(new o57(this.c, this.e, (Object) et7.a0(this.b).k0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                cn.g3(new o57((Object) et7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                my0 my0Var = (my0) this.c;
                int i23 = this.b;
                hy0 hy0Var = (hy0) this.d;
                jy0 jy0Var = (jy0) this.e;
                eqa.B(my0Var.Q).q0(cqa.g(hwc.h(my0Var.Q).f(), my0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    my0.t(i23, hy0Var, jy0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 9:
                gc1 gc1Var = (gc1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    pq7.v1(i24).o4(tL_users_userFull.users, false);
                    pq7.v1(i24).h4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                d8d.m(user2, false, userFull3 != null && userFull3.video_calls_available, gc1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                yx1 yx1Var = (yx1) this.c;
                yx1Var.getNotificationCenter().k(59, Long.valueOf(yx1Var.p6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(yx1Var.k5));
                yx1Var.T3 = null;
                return;
            case 12:
                yx1 yx1Var2 = (yx1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                yx1 yx1Var3 = (yx1) this.e;
                yx1Var2.getClass();
                if (zArr[0] || i25 != yx1Var2.xd || !yx1Var2.Y3 || yx1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                cn.h3(new hq1(yx1Var2, (byte) 26), 200L);
                yx1Var2.presentFragment(yx1Var3);
                if (!yx1Var2.c8() || yx1Var3.hideKeyboardOnShow() || (lu1Var = yx1Var3.e0) == null || lu1Var.getEditField() == null) {
                    return;
                }
                yx1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                yx1 yx1Var4 = (yx1) this.c;
                et7 et7Var = (et7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    et7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    et7Var.p(e3, true);
                }
                yx1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                j62 j62Var = (j62) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                n62 n62Var = j62Var.n;
                ew ewVar = n62Var.O;
                if (i27 == j62Var.h) {
                    if (i27 != -1) {
                        zo9 adapter = ewVar.getAdapter();
                        j62 j62Var2 = n62Var.U;
                        if (adapter != j62Var2) {
                            ewVar.setAdapter(j62Var2);
                        }
                    }
                    j62Var.d = arrayList7;
                    j62Var.e = arrayList8;
                    j62Var.f();
                    return;
                }
                return;
            case 15:
                u92 u92Var = (u92) this.c;
                t92 t92Var = (t92) this.d;
                a27 a27Var = (a27) this.e;
                int i28 = this.b;
                v92 v92Var = u92Var.T;
                ValueAnimator valueAnimator = v92Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                v92Var.b0 = null;
                u92Var.K = 0.0f;
                u92Var.f(t92Var, a27Var, i28);
                u92Var.j();
                u92Var.i(v92Var.h0, false);
                return;
            case 16:
                el.D(((g76) this.c).e, (h8c) this.d, new ri(this.b, (rg2) this.e, b));
                return;
            case 17:
                j03 j03Var = (j03) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = j03Var.M;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    j03Var.getMessagesController().o4(privacyrules.users, false);
                    j03Var.getMessagesController().h4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            j03Var.N = privacyrules.rules;
                            break;
                        case 1:
                            j03Var.O = privacyrules.rules;
                            break;
                        case 2:
                            j03Var.P = privacyrules.rules;
                            break;
                        case 3:
                            j03Var.Q = privacyrules.rules;
                            break;
                        case 4:
                            j03Var.R = privacyrules.rules;
                            break;
                        case 5:
                            j03Var.U = privacyrules.rules;
                            break;
                        case 6:
                            j03Var.V = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            j03Var.W = privacyrules.rules;
                            break;
                        case 8:
                            j03Var.X = privacyrules.rules;
                            break;
                        case 9:
                            j03Var.S = privacyrules.rules;
                            break;
                        case 11:
                            j03Var.Y = privacyrules.rules;
                            break;
                        case 12:
                            j03Var.Z = privacyrules.rules;
                            break;
                        case 13:
                            j03Var.a0 = privacyrules.rules;
                            break;
                        case 14:
                            j03Var.T = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                j03Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                p13 p13Var = (p13) this.c;
                uo9 uo9Var = (uo9) this.d;
                int i30 = this.b;
                h8c h8cVar = (h8c) this.e;
                if (p13Var.j != null) {
                    uo9Var.setOnItemClickListener((io9) null);
                    uo9Var.requestDisallowInterceptTouchEvent(true);
                    p13Var.j = null;
                    p13Var.m(cn.X(uo9Var.getContext()));
                    p13Var.i = false;
                    View view = p13Var.h;
                    if (view instanceof mmb) {
                        mmb mmbVar = (mmb) view;
                        TLRPC.Document sticker = mmbVar.getSticker();
                        xpa stickerPath = mmbVar.getStickerPath();
                        String W = fi7.W(mmbVar.getSticker(), null, Integer.valueOf(p13Var.r));
                        n13 n13Var = p13Var.l;
                        p13Var.j(sticker, stickerPath, W, n13Var != null ? n13Var.I(false) : null, null, i30, mmbVar.H, mmbVar.getParentObject(), p13Var.c0, 0);
                        mmbVar.setScaled(true);
                    } else if (view instanceof jmb) {
                        jmb jmbVar = (jmb) view;
                        TLRPC.Document sticker2 = jmbVar.getSticker();
                        n13 n13Var2 = p13Var.l;
                        p13Var.j(sticker2, null, null, n13Var2 != null ? n13Var2.I(false) : null, null, i30, false, jmbVar.getParentObject(), h8cVar, 0);
                        jmbVar.setScaled(true);
                        p13Var.i = jmbVar.h;
                    } else if (view instanceof t13) {
                        t13 t13Var = (t13) view;
                        TLRPC.Document document2 = t13Var.getDocument();
                        n13 n13Var3 = p13Var.l;
                        p13Var.j(document2, null, null, n13Var3 != null ? n13Var3.I(true) : null, t13Var.getBotInlineResult(), i30, false, t13Var.getBotInlineResult() != null ? t13Var.getInlineBot() : t13Var.getParentObject(), h8cVar, 0);
                        if (i30 != 1 || p13Var.m) {
                            t13Var.setScaled(true);
                        }
                    } else if (view instanceof h54) {
                        TLRPC.Document document3 = ((h54) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            p13Var.j(document3, null, fi7.W(document3, null, Integer.valueOf(p13Var.r)), null, null, i30, false, null, h8cVar, 0);
                        }
                    } else if (view instanceof y84) {
                        co span = ((y84) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = rn.e(p13Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            p13Var.j(document, null, fi7.W(document, null, Integer.valueOf(p13Var.r)), null, null, i30, false, null, h8cVar, 0);
                        }
                    } else {
                        if (!(view instanceof hzb)) {
                            return;
                        }
                        Drawable drawable2 = ((hzb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof rn ? ((rn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            p13Var.j(document5, null, fi7.W(document5, null, Integer.valueOf(p13Var.r)), null, null, i30, false, null, h8cVar, 0);
                        }
                    }
                    try {
                        p13Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    n13 n13Var4 = p13Var.l;
                    if (n13Var4 != null) {
                        n13Var4.v();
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
                es3 es3Var = (es3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                vh5 vh5Var = (vh5) this.e;
                ArrayList arrayList10 = es3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - es3Var.r0 >= 300) {
                    es3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = es3Var.b();
                    boolean z3 = es3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    th3 th3Var = es3Var.m0;
                    if (th3Var != null) {
                        th3Var.c = (int) (z4 ? 45L : 200L);
                        th3Var.d = (int) (z4 ? 80L : 200L);
                        th3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    es3Var.K0 = !z3;
                    vh5Var.setRightTextMargin(16);
                    String M0 = xo6.M0(es3Var.K0 ? 2131744892 : 2131744893, null);
                    boolean z5 = es3Var.K0;
                    nk nkVar = vh5Var.b;
                    nkVar.c(M0, true, z5);
                    nkVar.setVisibility(0);
                    es3Var.s0 = null;
                    View view2 = (View) vh5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!es3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    es3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (es3Var.K0) {
                        es3Var.q(i37, max);
                        if (z4) {
                            cn.h3(new n53(es3Var, i36, b2), 350L);
                        } else {
                            es3Var.g(i36);
                        }
                    } else {
                        es3Var.g(i36);
                        es3Var.p(i37, max);
                    }
                    dk3 dk3Var = es3Var.t0;
                    if (dk3Var != null) {
                        cn.r(dk3Var);
                    }
                    if (!z4) {
                        es3Var.q0 = false;
                        return;
                    }
                    es3Var.q0 = true;
                    dk3 dk3Var2 = new dk3(es3Var, view2, (byte) 10);
                    es3Var.t0 = dk3Var2;
                    cn.h3(dk3Var2, 400L);
                    return;
                }
                return;
            case 21:
                lfa lfaVar = (lfa) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = lfaVar.w0;
                if (i38 == lfaVar.h0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    lfaVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    lfaVar.x = messages_messages.next_rate;
                    lfaVar.H = str4;
                    pq7.v1(i39).o4(messages_messages.users, false);
                    pq7.v1(i39).h4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        lfaVar.y.add(new fi7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    pp3 pp3Var = lfaVar.Y;
                    if (pp3Var != null) {
                        pp3Var.d(lfaVar.H0 > 0, true);
                    }
                    lfaVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (eu3) this.d, (String) this.e, (byte[]) this.c);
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
                gq3 gq3Var = (gq3) this.e;
                String str5 = LaunchActivity.J1;
                j38.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (pq7.v1(launchActivity.S).C(bundle, gq3Var, null, null)) {
                    launchActivity.v0(new yx1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ u27(to9 to9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = to9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ u27(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ u27(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ u27(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ u27(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
