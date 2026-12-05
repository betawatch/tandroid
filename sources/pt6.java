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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pt6(int i, ArrayList arrayList, HashMap hashMap, fkc fkcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = fkcVar;
    }

    private final void a() {
        ld4 ld4Var = (ld4) this.c;
        bd4 bd4Var = (bd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ld4Var.k;
        int i2 = this.b;
        if (i2 == i && ld4Var.f && bd4Var != null) {
            bd4Var.run();
        }
        ld4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        rq4 rq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        fkc fkcVar = (fkc) this.d;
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
            rq4Var = new rq4(eVar, i, arrayList);
        } else {
            rq4Var = new rq4(eVar, i, null);
        }
        rq4Var.s2 = fkcVar;
        eVar.showDialog(rq4Var);
    }

    private final void c() {
        v75 v75Var = (v75) this.c;
        x6d x6dVar = (x6d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (v75Var.c(x6dVar, i)) {
            v75Var.f(str);
            return;
        }
        v75Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        u75 u75Var = (u75) this.c;
        x6d x6dVar = (x6d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        v75 v75Var = u75Var.c;
        if (v75Var.c(x6dVar, this.b)) {
            c cVar = v75Var.c;
            String str = v75Var.b;
            hw3 hw3Var = v75Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                xq8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                v75Var.d(sb.toString());
                v75Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                v75Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(v75Var.f, jSONObject.optString("id"))) {
                    v75Var.e = true;
                    v75Var.j = 0;
                    v75Var.l = SystemClock.elapsedRealtime();
                    pl.r(v75Var.o);
                    pl.r(hw3Var);
                    pl.f3(hw3Var, 15000L);
                    v75Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                v75Var.d("received pong");
                v75Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!v75Var.e) {
                v75Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    v75Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = xq8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                v75Var.d(p.toString());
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
                        v75Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        uh5 uh5Var = (uh5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        uh5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            pl.e3(new na5(uh5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = ag6.D0().S0(lowerCase, true, false);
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
                C1 = e97.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = kh7.s1(uh5Var.x.a).X1(Long.valueOf(C1));
            if (!bjc.D(X1)) {
                String lowerCase2 = bjc.r(X1).toLowerCase();
                String S02 = ag6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || io9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || io9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = bjc.p(X1);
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
        pl.e3(new na5(uh5Var, i, arrayList2, b));
    }

    private final void f() {
        hj5 hj5Var = (hj5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = hj5Var.Q;
        ArrayList arrayList = hj5Var.R;
        if (this.b == hj5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            hj5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    hj5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    hj5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                hj5Var.c0 = messages_messages.next_rate;
                kh7.s1(i).k4(messages_messages.users, false);
                kh7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    e97 e97Var = new e97(i, messages_messages.messages.get(i2), false, true);
                    e97Var.L5(str, true);
                    arrayList.add(e97Var);
                }
                hj5Var.Y = arrayList.size() >= hj5Var.Z;
                hj5Var.X();
            } else {
                hj5Var.Y = true;
                hj5Var.Z = arrayList.size();
            }
            hj5Var.O(true);
            if (isEmpty) {
                ((x3a) hj5Var).f0.w0.g1(0, 0);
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
                sw6 sw6Var = (sw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    sw6Var.c0[i5] = tL_messages_archivedStickers.count;
                    kh7.s1(sw6Var.currentAccount).Z3.edit().putInt(io9.j(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    sw6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                kh7 kh7Var = (kh7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = kh7Var.z0;
                kh7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                ew7 ew7Var = kh7Var.getNotificationsController().h0;
                ew7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new l40((Object) ew7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    kh7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        kh7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    kh7Var.getNotificationCenter().k(46, new Object[0]);
                }
                kh7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                lm6 lm6Var = kh7Var.V4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) lm6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = bjc.q(userFull2);
                    if (!bjc.d(requirementToContact, q)) {
                        if (q == null) {
                            lm6Var.l(j2);
                        } else {
                            lm6Var.k(j2, q);
                        }
                        z = true;
                        kh7Var.l4.N(user.id);
                        o4b.v(kh7Var.currentAccount, false).N(userFull2);
                        kh7Var.j1.remove(Long.valueOf(user.id));
                        kh7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + bjc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        kh7Var.k4(arrayList, false);
                        kh7Var.getMessagesStorage().o1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + bjc.p(userFull2.user))) {
                            i = 2;
                            kh7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            kh7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            kh7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        rt7 notificationCenter = kh7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            kh7Var.getNotificationCenter().k(rt7.l3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) kh7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    kh7Var.i5(null);
                                    kh7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    kh7Var.getNotificationCenter().k(3, new Object[0]);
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
                kh7Var.l4.N(user.id);
                o4b.v(kh7Var.currentAccount, false).N(userFull2);
                kh7Var.j1.remove(Long.valueOf(user.id));
                kh7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + bjc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                kh7Var.k4(arrayList2, false);
                kh7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + bjc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    kh7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                rt7 notificationCenter2 = kh7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) kh7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                yo5 yo5Var = (yo5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                xo5 xo5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) cq1.n(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (yo5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                d87 d87Var = new d87(r13, true, r13, xo5Var);
                                actionBarLayout.f0 = d87Var;
                                d87Var.L = true;
                                d87 d87Var2 = new d87(1, true, r13, xo5Var);
                                actionBarLayout.g0 = d87Var2;
                                d87Var2.L = true;
                            }
                            zv1 zv1Var = yo5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) xo5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) xo5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, zv1Var.a(i14, r13));
                            }
                        }
                        ArrayList<lwb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof ly0) {
                            actionBarLayout.c(((ly0) dialog2).P());
                        } else if (dialog2 instanceof xy) {
                            actionBarLayout.c(((xy) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (yo5Var.h != null) {
                                zv1 zv1Var2 = yo5Var.m;
                                if (zv1Var2 != null) {
                                    actionBarLayout.f0(zv1Var2);
                                }
                                yo5Var.h.run();
                            }
                            zv1 zv1Var3 = yo5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = zv1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(lvb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int i16 = zv1Var3 != null ? zv1Var3.i(i15) : lvb.w0(null, i15, true);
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
                                        ef4.g(e, true);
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
                        if (dialog3 instanceof ly0) {
                            actionBarLayout.a(((ly0) dialog3).P());
                        } else if (dialog3 instanceof xy) {
                            actionBarLayout.a(((xy) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r13 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!yo5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (yo5Var.d) {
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
                        tv1 tv1Var = yo5Var.j;
                        if (tv1Var != null) {
                            tv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i20 = lvb.a;
                    lvb.mm = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    tv1 tv1Var2 = yo5Var.i;
                    if (tv1Var2 != null) {
                        tv1Var2.run();
                    }
                    wv1 wv1Var = yo5Var.k;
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
                    animatorSet.addListener(new v5(actionBarLayout, yo5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(yo5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ru ruVar = (ru) this.c;
                int i21 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                ruVar.a(0, false);
                rj.c0(i21, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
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
                    oVar.v0[0].b.l1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                ih6 ih6Var = (ih6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ih6Var.f;
                if (i23 == ih6Var.s) {
                    ih6Var.w = false;
                    ih6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    mh0 mh0Var = ih6Var.n;
                    if (mh0Var != null) {
                        mh0Var.b();
                    }
                    ih6Var.f();
                    return;
                }
                return;
            case 6:
                pl.e3(new lw6(this.c, this.e, (Object) ak7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                pl.e3(new lw6((Object) ak7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                pw0 pw0Var = (pw0) this.c;
                int i24 = this.b;
                lw0 lw0Var = (lw0) this.d;
                nw0 nw0Var = (nw0) this.e;
                kea.B(pw0Var.N).q0(iea.g(nic.h(pw0Var.N).f(), pw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    pw0.t(i24, lw0Var, nw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 9:
                da1 da1Var = (da1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    kh7.s1(i25).k4(tL_users_userFull.users, false);
                    kh7.s1(i25).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                psc.m(user2, false, userFull3 != null && userFull3.video_calls_available, da1Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                bw1 bw1Var = (bw1) this.c;
                bw1Var.getNotificationCenter().k(59, Long.valueOf(bw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(bw1Var.g5));
                bw1Var.P3 = null;
                return;
            case 12:
                bw1 bw1Var2 = (bw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                bw1 bw1Var3 = (bw1) this.e;
                bw1Var2.getClass();
                if (zArr[0] || i26 != bw1Var2.md || !bw1Var2.U3 || bw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                pl.f3(new ho1(bw1Var2, (byte) 25), 200L);
                bw1Var2.presentFragment(bw1Var3);
                if (!bw1Var2.X7() || bw1Var3.hideKeyboardOnShow() || (ns1Var = bw1Var3.a0) == null || ns1Var.getEditField() == null) {
                    return;
                }
                bw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                bw1 bw1Var4 = (bw1) this.c;
                ak7 ak7Var = (ak7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ak7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    ak7Var.p(e3, true);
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
                su suVar = j42Var.L;
                if (i28 == f42Var.h) {
                    if (i28 != -1) {
                        yd9 adapter = suVar.getAdapter();
                        f42 f42Var2 = j42Var.R;
                        if (adapter != f42Var2) {
                            suVar.setAdapter(f42Var2);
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
                ws6 ws6Var = (ws6) this.e;
                int i29 = this.b;
                p72 p72Var = o72Var.Q;
                ValueAnimator valueAnimator = p72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                p72Var.V = null;
                o72Var.H = 0.0f;
                o72Var.f(n72Var, ws6Var, i29);
                o72Var.j();
                o72Var.i(p72Var.e0, false);
                return;
            case 16:
                rj.D(((ny5) this.c).e, (hvb) this.d, new eh(this.b, (wd2) this.e, b));
                return;
            case 17:
                ix2 ix2Var = (ix2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = ix2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    ix2Var.getMessagesController().k4(privacyrules.users, false);
                    ix2Var.getMessagesController().d4(privacyrules.chats, false);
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
                ix2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                oy2 oy2Var = (oy2) this.c;
                td9 td9Var = (td9) this.d;
                int i31 = this.b;
                hvb hvbVar = (hvb) this.e;
                if (oy2Var.j != null) {
                    td9Var.setOnItemClickListener((hd9) null);
                    td9Var.requestDisallowInterceptTouchEvent(true);
                    oy2Var.j = null;
                    oy2Var.m(pl.X(td9Var.getContext()));
                    oy2Var.i = false;
                    View view = oy2Var.h;
                    if (view instanceof eab) {
                        eab eabVar = (eab) view;
                        TLRPC.Document sticker = eabVar.getSticker();
                        dea stickerPath = eabVar.getStickerPath();
                        String V = e97.V(eabVar.getSticker(), null, Integer.valueOf(oy2Var.r));
                        my2 my2Var = oy2Var.l;
                        oy2Var.j(sticker, stickerPath, V, my2Var != null ? my2Var.E(false) : null, null, i31, eabVar.E, eabVar.getParentObject(), oy2Var.c0, 0);
                        eabVar.setScaled(true);
                    } else if (view instanceof bab) {
                        bab babVar = (bab) view;
                        TLRPC.Document sticker2 = babVar.getSticker();
                        my2 my2Var2 = oy2Var.l;
                        oy2Var.j(sticker2, null, null, my2Var2 != null ? my2Var2.E(false) : null, null, i31, false, babVar.getParentObject(), hvbVar, 0);
                        babVar.setScaled(true);
                        oy2Var.i = babVar.h;
                    } else if (view instanceof sy2) {
                        sy2 sy2Var = (sy2) view;
                        TLRPC.Document document2 = sy2Var.getDocument();
                        my2 my2Var3 = oy2Var.l;
                        oy2Var.j(document2, null, null, my2Var3 != null ? my2Var3.E(true) : null, sy2Var.getBotInlineResult(), i31, false, sy2Var.getBotInlineResult() != null ? sy2Var.getInlineBot() : sy2Var.getParentObject(), hvbVar, 0);
                        if (i31 != 1 || oy2Var.m) {
                            sy2Var.setScaled(true);
                        }
                    } else if (view instanceof i04) {
                        TLRPC.Document document3 = ((i04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            oy2Var.j(document3, null, e97.V(document3, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, hvbVar, 0);
                        }
                    } else if (view instanceof b44) {
                        pm span = ((b44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = em.e(oy2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            oy2Var.j(document, null, e97.V(document, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, hvbVar, 0);
                        }
                    } else {
                        if (!(view instanceof imb)) {
                            return;
                        }
                        Drawable drawable2 = ((imb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof em ? ((em) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            oy2Var.j(document5, null, e97.V(document5, null, Integer.valueOf(oy2Var.r)), null, null, i31, false, null, hvbVar, 0);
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
                    pl.r(runnable2);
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
                q95 q95Var = (q95) this.e;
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
                    q95Var.setRightTextMargin(16);
                    String M0 = ag6.M0(qn3Var.H0 ? 2131745011 : 2131745012, null);
                    boolean z5 = qn3Var.H0;
                    aj ajVar = q95Var.b;
                    ajVar.c(M0, true, z5);
                    ajVar.setVisibility(0);
                    qn3Var.p0 = null;
                    View view2 = (View) q95Var.getParent();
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
                            pl.f3(new en3(qn3Var, i37, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            qn3Var.g(i37);
                        }
                    } else {
                        qn3Var.g(i37);
                        qn3Var.p(i38, max);
                    }
                    ui3 ui3Var = qn3Var.q0;
                    if (ui3Var != null) {
                        pl.r(ui3Var);
                    }
                    if (!z4) {
                        qn3Var.n0 = false;
                        return;
                    }
                    qn3Var.n0 = true;
                    ui3 ui3Var2 = new ui3(qn3Var, view2, b2);
                    qn3Var.q0 = ui3Var2;
                    pl.f3(ui3Var2, 400L);
                    return;
                }
                return;
            case 21:
                z3a z3aVar = (z3a) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = z3aVar.t0;
                if (i39 == z3aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    z3aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    z3aVar.x = messages_messages.next_rate;
                    z3aVar.E = str4;
                    kh7.s1(i40).k4(messages_messages.users, false);
                    kh7.s1(i40).d4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        z3aVar.y.add(new e97(i40, messages_messages.messages.get(i41), false, true));
                    }
                    al3 al3Var = z3aVar.V;
                    if (al3Var != null) {
                        al3Var.d(z3aVar.E0 > 0, true);
                    }
                    z3aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (mp3) this.d, (String) this.e, (byte[]) this.c);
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
                rt7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (kh7.s1(launchActivity.P).C(bundle, rl3Var, null, null)) {
                    launchActivity.u0(new bw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pt6(sd9 sd9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = sd9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ pt6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ pt6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ pt6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ pt6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
