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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rw6(int i, ArrayList arrayList, HashMap hashMap, cqc cqcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = cqcVar;
    }

    private final void a() {
        ge4 ge4Var = (ge4) this.c;
        wd4 wd4Var = (wd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ge4Var.k;
        int i2 = this.b;
        if (i2 == i && ge4Var.f && wd4Var != null) {
            wd4Var.run();
        }
        ge4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        mr4 mr4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        cqc cqcVar = (cqc) this.d;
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
                    arrayList.add(Long.valueOf(qi3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            mr4Var = new mr4(eVar, i, arrayList);
        } else {
            mr4Var = new mr4(eVar, i, null);
        }
        mr4Var.s2 = cqcVar;
        eVar.showDialog(mr4Var);
    }

    private final void c() {
        ia5 ia5Var = (ia5) this.c;
        cdd cddVar = (cdd) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (ia5Var.c(cddVar, i)) {
            ia5Var.f(str);
            return;
        }
        ia5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        ha5 ha5Var = (ha5) this.c;
        cdd cddVar = (cdd) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        ia5 ia5Var = ha5Var.c;
        if (ia5Var.c(cddVar, this.b)) {
            c cVar = ia5Var.c;
            String str = ia5Var.b;
            gx3 gx3Var = ia5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                vu8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                ia5Var.d(sb.toString());
                ia5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                ia5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(ia5Var.f, jSONObject.optString("id"))) {
                    ia5Var.e = true;
                    ia5Var.j = 0;
                    ia5Var.l = SystemClock.elapsedRealtime();
                    bm.r(ia5Var.o);
                    bm.r(gx3Var);
                    bm.h3(gx3Var, 15000L);
                    ia5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                ia5Var.d("received pong");
                ia5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!ia5Var.e) {
                ia5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    ia5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = vu8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                ia5Var.d(p.toString());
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
                        ia5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long F1;
        ok5 ok5Var = (ok5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ok5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            bm.g3(new ga5(ok5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = wi6.D0().S0(lowerCase, true, false);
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
                F1 = fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            TLRPC.User Z1 = pk7.u1(ok5Var.x.a).Z1(Long.valueOf(F1));
            if (!moc.D(Z1)) {
                String lowerCase2 = moc.r(Z1).toLowerCase();
                String S02 = wi6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || nu9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || nu9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = moc.p(Z1);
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
        bm.g3(new ga5(ok5Var, i, arrayList2, b));
    }

    private final void f() {
        bm5 bm5Var = (bm5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = bm5Var.Q;
        ArrayList arrayList = bm5Var.R;
        if (this.b == bm5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            bm5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    bm5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    bm5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                bm5Var.c0 = messages_messages.next_rate;
                pk7.u1(i).m4(messages_messages.users, false);
                pk7.u1(i).f4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    fc7 fc7Var = new fc7(i, messages_messages.messages.get(i2), false, true);
                    fc7Var.W5(str, true);
                    arrayList.add(fc7Var);
                }
                bm5Var.Y = arrayList.size() >= bm5Var.Z;
                bm5Var.X();
            } else {
                bm5Var.Y = true;
                bm5Var.Z = arrayList.size();
            }
            bm5Var.O(true);
            if (isEmpty) {
                ((z7a) bm5Var).f0.w0.g1(0, 0);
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
        ps1 ps1Var;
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
                uz6 uz6Var = (uz6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    uz6Var.c0[i5] = tL_messages_archivedStickers.count;
                    pk7.u1(uz6Var.currentAccount).Z3.edit().putInt(nu9.k(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    uz6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                pk7 pk7Var = (pk7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                pk7Var.I4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                jz7 jz7Var = pk7Var.getNotificationsController().h0;
                jz7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new w40((Object) jz7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    pk7Var.getMediaDataController().I1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        pk7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    pk7Var.getNotificationCenter().k(46, new Object[0]);
                }
                pk7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                kp6 kp6Var = pk7Var.X4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) kp6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = moc.q(userFull2);
                    if (!moc.d(requirementToContact, q)) {
                        if (q == null) {
                            kp6Var.l(j2);
                        } else {
                            kp6Var.k(j2, q);
                        }
                        z = true;
                        pk7Var.l4.N(user.id);
                        a9b.v(pk7Var.currentAccount, false).N(userFull2);
                        pk7Var.j1.remove(Long.valueOf(user.id));
                        pk7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + moc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        pk7Var.m4(arrayList, false);
                        pk7Var.getMessagesStorage().q1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + moc.p(userFull2.user))) {
                            i = 2;
                            pk7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            pk7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            pk7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        xw7 notificationCenter = pk7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            pk7Var.getNotificationCenter().k(xw7.o3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) pk7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    pk7Var.k5(null);
                                    pk7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    pk7Var.getNotificationCenter().k(3, new Object[0]);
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
                pk7Var.l4.N(user.id);
                a9b.v(pk7Var.currentAccount, false).N(userFull2);
                pk7Var.j1.remove(Long.valueOf(user.id));
                pk7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + moc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                pk7Var.m4(arrayList2, false);
                pk7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + moc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    pk7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                xw7 notificationCenter2 = pk7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) pk7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                sr5 sr5Var = (sr5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                rr5 rr5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) xr1.p(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (sr5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                eb7 eb7Var = new eb7(r13, true, r13, rr5Var);
                                actionBarLayout.f0 = eb7Var;
                                eb7Var.L = true;
                                eb7 eb7Var2 = new eb7(1, true, r13, rr5Var);
                                actionBarLayout.g0 = eb7Var2;
                                eb7Var2.L = true;
                            }
                            xv1 xv1Var = sr5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) rr5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) rr5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, xv1Var.k(i14, r13));
                            }
                        }
                        ArrayList<t1c> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof ry0) {
                            actionBarLayout.c(((ry0) dialog2).P());
                        } else if (dialog2 instanceof hz) {
                            actionBarLayout.c(((hz) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (sr5Var.h != null) {
                                xv1 xv1Var2 = sr5Var.m;
                                if (xv1Var2 != null) {
                                    actionBarLayout.e0(xv1Var2);
                                }
                                sr5Var.h.run();
                            }
                            xv1 xv1Var3 = sr5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = xv1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(p0c.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int h = xv1Var3 != null ? xv1Var3.h(i15) : p0c.v0(null, i15, true);
                                            int i16 = actionBarLayout.l0[i15];
                                            if (h != i16 && ActionBarLayout.w(i15, i16, h)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i17 = actionBarLayout.p0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.n0[i17] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i17] = h;
                                                actionBarLayout.p0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Throwable th) {
                                        actionBarLayout.l0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    actionBarLayout.p0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.l0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof ry0) {
                            actionBarLayout.a(((ry0) dialog3).P());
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
                    if (!sr5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (sr5Var.d) {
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
                        rv1 rv1Var = sr5Var.j;
                        if (rv1Var != null) {
                            rv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = p0c.a;
                    p0c.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    rv1 rv1Var2 = sr5Var.i;
                    if (rv1Var2 != null) {
                        rv1Var2.run();
                    }
                    uv1 uv1Var = sr5Var.k;
                    actionBarLayout.h0 = uv1Var;
                    if (uv1Var != null) {
                        xv1 xv1Var4 = uv1Var.a;
                        xv1Var4.z.B0.invalidate();
                        xv1Var4.m.K = 0.0f;
                        xv1Var4.n.K = 0.0f;
                        xv1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, sr5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(sr5Var.l);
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
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = (TLMethod_channels_joinChannel) this.e;
                bvVar.a(0, false);
                dk.c0(i20, tL_error2, null, tLMethod_channels_joinChannel, Boolean.TRUE);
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
                    oVar.v0[0].b.n1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                ek6 ek6Var = (ek6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ek6Var.f;
                if (i22 == ek6Var.s) {
                    ek6Var.w = false;
                    ek6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    xh0 xh0Var = ek6Var.n;
                    if (xh0Var != null) {
                        xh0Var.b();
                    }
                    ek6Var.f();
                    return;
                }
                return;
            case 6:
                bm.g3(new lz6(this.c, this.e, (Object) en7.a0(this.b).k0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                bm.g3(new lz6((Object) en7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                vw0 vw0Var = (vw0) this.c;
                int i23 = this.b;
                qw0 qw0Var = (qw0) this.d;
                sw0 sw0Var = (sw0) this.e;
                pia.B(vw0Var.N).q0(nia.g(znc.h(vw0Var.N).f(), vw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    vw0.t(i23, qw0Var, sw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 9:
                na1 na1Var = (na1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    pk7.u1(i24).m4(tL_users_userFull.users, false);
                    pk7.u1(i24).f4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                syc.m(user2, false, userFull3 != null && userFull3.video_calls_available, na1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                zv1 zv1Var = (zv1) this.c;
                zv1Var.getNotificationCenter().k(59, Long.valueOf(zv1Var.m6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(zv1Var.h5));
                zv1Var.Q3 = null;
                return;
            case 12:
                zv1 zv1Var2 = (zv1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                zv1 zv1Var3 = (zv1) this.e;
                zv1Var2.getClass();
                if (zArr[0] || i25 != zv1Var2.sd || !zv1Var2.V3 || zv1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                bm.h3(new ko1(zv1Var2, (byte) 26), 200L);
                zv1Var2.presentFragment(zv1Var3);
                if (!zv1Var2.V7() || zv1Var3.hideKeyboardOnShow() || (ps1Var = zv1Var3.b0) == null || ps1Var.getEditField() == null) {
                    return;
                }
                zv1Var3.b0.getEditField().requestFocus();
                return;
            case 13:
                zv1 zv1Var4 = (zv1) this.c;
                en7 en7Var = (en7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    en7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    en7Var.p(e3, true);
                }
                zv1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                e42 e42Var = (e42) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                i42 i42Var = e42Var.n;
                cv cvVar = i42Var.L;
                if (i27 == e42Var.h) {
                    if (i27 != -1) {
                        gi9 adapter = cvVar.getAdapter();
                        e42 e42Var2 = i42Var.R;
                        if (adapter != e42Var2) {
                            cvVar.setAdapter(e42Var2);
                        }
                    }
                    e42Var.d = arrayList7;
                    e42Var.e = arrayList8;
                    e42Var.f();
                    return;
                }
                return;
            case 15:
                p72 p72Var = (p72) this.c;
                o72 o72Var = (o72) this.d;
                xv6 xv6Var = (xv6) this.e;
                int i28 = this.b;
                q72 q72Var = p72Var.Q;
                ValueAnimator valueAnimator = q72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                q72Var.V = null;
                p72Var.H = 0.0f;
                p72Var.f(o72Var, xv6Var, i28);
                p72Var.j();
                p72Var.i(q72Var.e0, false);
                return;
            case 16:
                dk.D(((g16) this.c).e, (k0c) this.d, new qh(this.b, (ke2) this.e, b));
                return;
            case 17:
                yx2 yx2Var = (yx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = yx2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    yx2Var.getMessagesController().m4(privacyrules.users, false);
                    yx2Var.getMessagesController().f4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            yx2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            yx2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            yx2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            yx2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            yx2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            yx2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            yx2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            yx2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            yx2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            yx2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            yx2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            yx2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            yx2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            yx2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                yx2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                fz2 fz2Var = (fz2) this.c;
                bi9 bi9Var = (bi9) this.d;
                int i30 = this.b;
                k0c k0cVar = (k0c) this.e;
                if (fz2Var.j != null) {
                    bi9Var.setOnItemClickListener((ph9) null);
                    bi9Var.requestDisallowInterceptTouchEvent(true);
                    fz2Var.j = null;
                    fz2Var.m(bm.X(bi9Var.getContext()));
                    fz2Var.i = false;
                    View view = fz2Var.h;
                    if (view instanceof reb) {
                        reb rebVar = (reb) view;
                        TLRPC.Document sticker = rebVar.getSticker();
                        iia stickerPath = rebVar.getStickerPath();
                        String W = fc7.W(rebVar.getSticker(), null, Integer.valueOf(fz2Var.r));
                        dz2 dz2Var = fz2Var.l;
                        fz2Var.j(sticker, stickerPath, W, dz2Var != null ? dz2Var.E(false) : null, null, i30, rebVar.E, rebVar.getParentObject(), fz2Var.c0, 0);
                        rebVar.setScaled(true);
                    } else if (view instanceof oeb) {
                        oeb oebVar = (oeb) view;
                        TLRPC.Document sticker2 = oebVar.getSticker();
                        dz2 dz2Var2 = fz2Var.l;
                        fz2Var.j(sticker2, null, null, dz2Var2 != null ? dz2Var2.E(false) : null, null, i30, false, oebVar.getParentObject(), k0cVar, 0);
                        oebVar.setScaled(true);
                        fz2Var.i = oebVar.h;
                    } else if (view instanceof jz2) {
                        jz2 jz2Var = (jz2) view;
                        TLRPC.Document document2 = jz2Var.getDocument();
                        dz2 dz2Var3 = fz2Var.l;
                        fz2Var.j(document2, null, null, dz2Var3 != null ? dz2Var3.E(true) : null, jz2Var.getBotInlineResult(), i30, false, jz2Var.getBotInlineResult() != null ? jz2Var.getInlineBot() : jz2Var.getParentObject(), k0cVar, 0);
                        if (i30 != 1 || fz2Var.m) {
                            jz2Var.setScaled(true);
                        }
                    } else if (view instanceof e14) {
                        TLRPC.Document document3 = ((e14) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            fz2Var.j(document3, null, fc7.W(document3, null, Integer.valueOf(fz2Var.r)), null, null, i30, false, null, k0cVar, 0);
                        }
                    } else if (view instanceof w44) {
                        bn span = ((w44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = qm.e(fz2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            fz2Var.j(document, null, fc7.W(document, null, Integer.valueOf(fz2Var.r)), null, null, i30, false, null, k0cVar, 0);
                        }
                    } else {
                        if (!(view instanceof mrb)) {
                            return;
                        }
                        Drawable drawable2 = ((mrb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof qm ? ((qm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            fz2Var.j(document5, null, fc7.W(document5, null, Integer.valueOf(fz2Var.r)), null, null, i30, false, null, k0cVar, 0);
                        }
                    }
                    try {
                        fz2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    dz2 dz2Var4 = fz2Var.l;
                    if (dz2Var4 != null) {
                        dz2Var4.r();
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
                mo3 mo3Var = (mo3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                ec5 ec5Var = (ec5) this.e;
                ArrayList arrayList10 = mo3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - mo3Var.o0 >= 300) {
                    mo3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = mo3Var.b();
                    boolean z3 = mo3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i33) + i32) + 1;
                    qe3 qe3Var = mo3Var.j0;
                    if (qe3Var != null) {
                        qe3Var.c = (int) (z4 ? 45L : 200L);
                        qe3Var.d = (int) (z4 ? 80L : 200L);
                        qe3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    mo3Var.H0 = !z3;
                    ec5Var.setRightTextMargin(16);
                    String M0 = wi6.M0(mo3Var.H0 ? 2131744923 : 2131744924, null);
                    boolean z5 = mo3Var.H0;
                    mj mjVar = ec5Var.b;
                    mjVar.c(M0, true, z5);
                    mjVar.setVisibility(0);
                    mo3Var.p0 = null;
                    View view2 = (View) ec5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!mo3Var.H0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    mo3Var.p0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (mo3Var.H0) {
                        mo3Var.q(i37, max);
                        if (z4) {
                            bm.h3(new d33(mo3Var, i36, b3), 350L);
                        } else {
                            mo3Var.g(i36);
                        }
                    } else {
                        mo3Var.g(i36);
                        mo3Var.p(i37, max);
                    }
                    uj3 uj3Var = mo3Var.q0;
                    if (uj3Var != null) {
                        bm.r(uj3Var);
                    }
                    if (!z4) {
                        mo3Var.n0 = false;
                        return;
                    }
                    mo3Var.n0 = true;
                    uj3 uj3Var2 = new uj3(mo3Var, view2, b2);
                    mo3Var.q0 = uj3Var2;
                    bm.h3(uj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                mo3 mo3Var2 = (mo3) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = mo3Var2.t0;
                if (i38 == mo3Var2.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    mo3Var2.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    mo3Var2.x = messages_messages.next_rate;
                    mo3Var2.E = str4;
                    pk7.u1(i39).m4(messages_messages.users, false);
                    pk7.u1(i39).f4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        mo3Var2.y.add(new fc7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    wl3 wl3Var = mo3Var2.V;
                    if (wl3Var != null) {
                        wl3Var.d(mo3Var2.E0 > 0, true);
                    }
                    mo3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (mq3) this.d, (String) this.e, (byte[]) this.c);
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
                om3 om3Var = (om3) this.e;
                String str5 = LaunchActivity.G1;
                xw7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (pk7.u1(launchActivity.P).C(bundle, om3Var, null, null)) {
                    launchActivity.v0(new zv1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rw6(ai9 ai9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = ai9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ rw6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ rw6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ rw6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ rw6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
