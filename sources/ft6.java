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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ft6(int i, ArrayList arrayList, HashMap hashMap, qic qicVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = qicVar;
    }

    private final void a() {
        bd4 bd4Var = (bd4) this.c;
        rc4 rc4Var = (rc4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = bd4Var.k;
        int i2 = this.b;
        if (i2 == i && bd4Var.f && rc4Var != null) {
            rc4Var.run();
        }
        bd4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        jq4 jq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        qic qicVar = (qic) this.d;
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
                    arrayList.add(Long.valueOf(vh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            jq4Var = new jq4(eVar, i, arrayList);
        } else {
            jq4Var = new jq4(eVar, i, null);
        }
        jq4Var.s2 = qicVar;
        eVar.showDialog(jq4Var);
    }

    private final void c() {
        n75 n75Var = (n75) this.c;
        i5d i5dVar = (i5d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (n75Var.c(i5dVar, i)) {
            n75Var.f(str);
            return;
        }
        n75Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        m75 m75Var = (m75) this.c;
        i5d i5dVar = (i5d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        n75 n75Var = m75Var.c;
        if (n75Var.c(i5dVar, this.b)) {
            c cVar = n75Var.c;
            String str = n75Var.b;
            gw3 gw3Var = n75Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                op8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                n75Var.d(sb.toString());
                n75Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                n75Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(n75Var.f, jSONObject.optString("id"))) {
                    n75Var.e = true;
                    n75Var.j = 0;
                    n75Var.l = SystemClock.elapsedRealtime();
                    pl.r(n75Var.o);
                    pl.r(gw3Var);
                    pl.f3(gw3Var, 15000L);
                    n75Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                n75Var.d("received pong");
                n75Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!n75Var.e) {
                n75Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    n75Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = op8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                n75Var.d(p.toString());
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
                        n75Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        mh5 mh5Var = (mh5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        mh5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            pl.e3(new fa5(mh5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = qf6.D0().S0(lowerCase, true, false);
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
                C1 = u87.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = ah7.s1(mh5Var.x.a).X1(Long.valueOf(C1));
            if (!mhc.D(X1)) {
                String lowerCase2 = mhc.r(X1).toLowerCase();
                String S02 = qf6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || ep9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || ep9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = mhc.p(X1);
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
        pl.e3(new fa5(mh5Var, i, arrayList2, b));
    }

    private final void f() {
        zi5 zi5Var = (zi5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = zi5Var.Q;
        ArrayList arrayList = zi5Var.R;
        if (this.b == zi5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            zi5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    zi5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    zi5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                zi5Var.c0 = messages_messages.next_rate;
                ah7.s1(i).k4(messages_messages.users, false);
                ah7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    u87 u87Var = new u87(i, messages_messages.messages.get(i2), false, true);
                    u87Var.L5(str, true);
                    arrayList.add(u87Var);
                }
                zi5Var.Y = arrayList.size() >= zi5Var.Z;
                zi5Var.X();
            } else {
                zi5Var.Y = true;
                zi5Var.Z = arrayList.size();
            }
            zi5Var.O(true);
            if (isEmpty) {
                ((q2a) zi5Var).f0.w0.g1(0, 0);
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
        os1 os1Var;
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
                iw6 iw6Var = (iw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    iw6Var.c0[i5] = tL_messages_archivedStickers.count;
                    ah7.s1(iw6Var.currentAccount).Z3.edit().putInt(ep9.j(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    iw6Var.getNotificationCenter().k(89, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                ah7 ah7Var = (ah7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = ah7Var.z0;
                ah7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                uu7 uu7Var = ah7Var.getNotificationsController().h0;
                uu7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new l40((Object) uu7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    ah7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        ah7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ah7Var.getNotificationCenter().k(44, new Object[0]);
                }
                ah7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                bm6 bm6Var = ah7Var.V4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) bm6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = mhc.q(userFull2);
                    if (!mhc.d(requirementToContact, q)) {
                        if (q == null) {
                            bm6Var.l(j2);
                        } else {
                            bm6Var.k(j2, q);
                        }
                        z = true;
                        ah7Var.l4.M(user.id);
                        c3b.v(ah7Var.currentAccount, false).N(userFull2);
                        ah7Var.j1.remove(Long.valueOf(user.id));
                        ah7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + mhc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        ah7Var.k4(arrayList, false);
                        ah7Var.getMessagesStorage().o1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + mhc.p(userFull2.user))) {
                            i = 2;
                            ah7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            ah7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            ah7Var.getNotificationCenter().k(67, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        es7 notificationCenter = ah7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(68, objArr);
                        if (z) {
                            ah7Var.getNotificationCenter().k(es7.j3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) ah7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    ah7Var.i5(null);
                                    ah7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    ah7Var.getNotificationCenter().k(3, new Object[0]);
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
                ah7Var.l4.M(user.id);
                c3b.v(ah7Var.currentAccount, false).N(userFull2);
                ah7Var.j1.remove(Long.valueOf(user.id));
                ah7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + mhc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                ah7Var.k4(arrayList2, false);
                ah7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + mhc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    ah7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                es7 notificationCenter2 = ah7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(68, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) ah7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                ro5 ro5Var = (ro5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                qo5 qo5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) dq1.n(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (ro5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                t77 t77Var = new t77(r13, true, r13, qo5Var);
                                actionBarLayout.f0 = t77Var;
                                t77Var.L = true;
                                t77 t77Var2 = new t77(1, true, r13, qo5Var);
                                actionBarLayout.g0 = t77Var2;
                                t77Var2.L = true;
                            }
                            aw1 aw1Var = ro5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) qo5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) qo5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, aw1Var.a(i14, r13));
                            }
                        }
                        ArrayList<wub> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof ly0) {
                            actionBarLayout.c(((ly0) dialog2).P());
                        } else if (dialog2 instanceof xy) {
                            actionBarLayout.c(((xy) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (ro5Var.h != null) {
                                aw1 aw1Var2 = ro5Var.m;
                                if (aw1Var2 != null) {
                                    actionBarLayout.f0(aw1Var2);
                                }
                                ro5Var.h.run();
                            }
                            aw1 aw1Var3 = ro5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = aw1Var3;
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
                                            int i16 = aw1Var3 != null ? aw1Var3.i(i15) : wtb.w0(null, i15, true);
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
                                        ve4.g(e, true);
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
                    if (!ro5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (ro5Var.d) {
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
                        uv1 uv1Var = ro5Var.j;
                        if (uv1Var != null) {
                            uv1Var.run();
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
                    uv1 uv1Var2 = ro5Var.i;
                    if (uv1Var2 != null) {
                        uv1Var2.run();
                    }
                    xv1 xv1Var = ro5Var.k;
                    actionBarLayout.h0 = xv1Var;
                    if (xv1Var != null) {
                        aw1 aw1Var4 = xv1Var.a;
                        aw1Var4.G.A0.invalidate();
                        aw1Var4.t.K = 0.0f;
                        aw1Var4.u.K = 0.0f;
                        aw1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, ro5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(ro5Var.l);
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
                    oVar.v0[0].b.m1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                yg6 yg6Var = (yg6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = yg6Var.f;
                if (i23 == yg6Var.s) {
                    yg6Var.w = false;
                    yg6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    mh0 mh0Var = yg6Var.n;
                    if (mh0Var != null) {
                        mh0Var.b();
                    }
                    yg6Var.f();
                    return;
                }
                return;
            case 6:
                pl.e3(new bw6(this.c, this.e, (Object) pj7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                pl.e3(new bw6((Object) pj7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                pw0 pw0Var = (pw0) this.c;
                int i24 = this.b;
                lw0 lw0Var = (lw0) this.d;
                nw0 nw0Var = (nw0) this.e;
                dda.B(pw0Var.N).q0(bda.g(ygc.h(pw0Var.N).f(), pw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    pw0.t(i24, lw0Var, nw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                da1 da1Var = (da1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    ah7.s1(i25).k4(tL_users_userFull.users, false);
                    ah7.s1(i25).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                brc.m(user2, false, userFull3 != null && userFull3.video_calls_available, da1Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                cw1 cw1Var = (cw1) this.c;
                cw1Var.getNotificationCenter().k(57, Long.valueOf(cw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(cw1Var.g5));
                cw1Var.P3 = null;
                return;
            case 12:
                cw1 cw1Var2 = (cw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                cw1 cw1Var3 = (cw1) this.e;
                cw1Var2.getClass();
                if (zArr[0] || i26 != cw1Var2.hd || !cw1Var2.U3 || cw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                pl.f3(new no1(cw1Var2, (byte) 23), 200L);
                cw1Var2.presentFragment(cw1Var3);
                if (!cw1Var2.X7() || cw1Var3.hideKeyboardOnShow() || (os1Var = cw1Var3.a0) == null || os1Var.getEditField() == null) {
                    return;
                }
                cw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                cw1 cw1Var4 = (cw1) this.c;
                pj7 pj7Var = (pj7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    pj7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    pj7Var.p(e3, true);
                }
                cw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                g42 g42Var = (g42) this.c;
                int i28 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                k42 k42Var = g42Var.n;
                su suVar = k42Var.L;
                if (i28 == g42Var.h) {
                    if (i28 != -1) {
                        sc9 adapter = suVar.getAdapter();
                        g42 g42Var2 = k42Var.R;
                        if (adapter != g42Var2) {
                            suVar.setAdapter(g42Var2);
                        }
                    }
                    g42Var.d = arrayList7;
                    g42Var.e = arrayList8;
                    g42Var.f();
                    return;
                }
                return;
            case 15:
                p72 p72Var = (p72) this.c;
                o72 o72Var = (o72) this.d;
                ms6 ms6Var = (ms6) this.e;
                int i29 = this.b;
                q72 q72Var = p72Var.Q;
                ValueAnimator valueAnimator = q72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                q72Var.V = null;
                p72Var.H = 0.0f;
                p72Var.f(o72Var, ms6Var, i29);
                p72Var.j();
                p72Var.i(q72Var.e0, false);
                return;
            case 16:
                rj.D(((dy5) this.c).e, (stb) this.d, new eh(this.b, (xd2) this.e, b));
                return;
            case 17:
                jx2 jx2Var = (jx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = jx2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    jx2Var.getMessagesController().k4(privacyrules.users, false);
                    jx2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i30) {
                        case 0:
                            jx2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            jx2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            jx2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            jx2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            jx2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            jx2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            jx2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            jx2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            jx2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            jx2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            jx2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            jx2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            jx2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            jx2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i30] = 2;
                } else {
                    iArr6[i30] = 0;
                }
                jx2Var.getNotificationCenter().k(48, new Object[0]);
                return;
            case 18:
                py2 py2Var = (py2) this.c;
                mc9 mc9Var = (mc9) this.d;
                int i31 = this.b;
                stb stbVar = (stb) this.e;
                if (py2Var.j != null) {
                    mc9Var.setOnItemClickListener((ac9) null);
                    mc9Var.requestDisallowInterceptTouchEvent(true);
                    py2Var.j = null;
                    py2Var.m(pl.X(mc9Var.getContext()));
                    py2Var.i = false;
                    View view = py2Var.h;
                    if (view instanceof r8b) {
                        r8b r8bVar = (r8b) view;
                        TLRPC.Document sticker = r8bVar.getSticker();
                        wca stickerPath = r8bVar.getStickerPath();
                        String V = u87.V(r8bVar.getSticker(), null, Integer.valueOf(py2Var.r));
                        ny2 ny2Var = py2Var.l;
                        py2Var.j(sticker, stickerPath, V, ny2Var != null ? ny2Var.D(false) : null, null, i31, r8bVar.E, r8bVar.getParentObject(), py2Var.c0, 0);
                        r8bVar.setScaled(true);
                    } else if (view instanceof o8b) {
                        o8b o8bVar = (o8b) view;
                        TLRPC.Document sticker2 = o8bVar.getSticker();
                        ny2 ny2Var2 = py2Var.l;
                        py2Var.j(sticker2, null, null, ny2Var2 != null ? ny2Var2.D(false) : null, null, i31, false, o8bVar.getParentObject(), stbVar, 0);
                        o8bVar.setScaled(true);
                        py2Var.i = o8bVar.h;
                    } else if (view instanceof ty2) {
                        ty2 ty2Var = (ty2) view;
                        TLRPC.Document document2 = ty2Var.getDocument();
                        ny2 ny2Var3 = py2Var.l;
                        py2Var.j(document2, null, null, ny2Var3 != null ? ny2Var3.D(true) : null, ty2Var.getBotInlineResult(), i31, false, ty2Var.getBotInlineResult() != null ? ty2Var.getInlineBot() : ty2Var.getParentObject(), stbVar, 0);
                        if (i31 != 1 || py2Var.m) {
                            ty2Var.setScaled(true);
                        }
                    } else if (view instanceof i04) {
                        TLRPC.Document document3 = ((i04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            py2Var.j(document3, null, u87.V(document3, null, Integer.valueOf(py2Var.r)), null, null, i31, false, null, stbVar, 0);
                        }
                    } else if (view instanceof b44) {
                        pm span = ((b44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = em.e(py2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            py2Var.j(document, null, u87.V(document, null, Integer.valueOf(py2Var.r)), null, null, i31, false, null, stbVar, 0);
                        }
                    } else {
                        if (!(view instanceof vkb)) {
                            return;
                        }
                        Drawable drawable2 = ((vkb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof em ? ((em) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            py2Var.j(document5, null, u87.V(document5, null, Integer.valueOf(py2Var.r)), null, null, i31, false, null, stbVar, 0);
                        }
                    }
                    try {
                        py2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    ny2 ny2Var4 = py2Var.l;
                    if (ny2Var4 != null) {
                        ny2Var4.q();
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
                rn3 rn3Var = (rn3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i33 = this.b;
                i95 i95Var = (i95) this.e;
                ArrayList arrayList10 = rn3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - rn3Var.o0 >= 300) {
                    rn3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i34 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = rn3Var.b();
                    boolean z3 = rn3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i34) + i33) + 1;
                    zd3 zd3Var = rn3Var.j0;
                    if (zd3Var != null) {
                        zd3Var.c = (int) (z4 ? 45L : 200L);
                        zd3Var.d = (int) (z4 ? 80L : 200L);
                        zd3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    rn3Var.H0 = !z3;
                    i95Var.setRightTextMargin(16);
                    String M0 = qf6.M0(rn3Var.H0 ? 2131745052 : 2131745053, null);
                    boolean z5 = rn3Var.H0;
                    aj ajVar = i95Var.b;
                    ajVar.c(M0, true, z5);
                    ajVar.setVisibility(0);
                    rn3Var.p0 = null;
                    View view2 = (View) i95Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i35 = (!rn3Var.H0 ? i33 + min2 : i34 + i33) + 1;
                        int i36 = 0;
                        while (true) {
                            if (i36 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i36);
                                if (RecyclerView.S(childAt) == i35) {
                                    rn3Var.p0 = childAt;
                                } else {
                                    i36++;
                                }
                            }
                        }
                    }
                    int i37 = i33 + min2;
                    int i38 = i37 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (rn3Var.H0) {
                        rn3Var.q(i38, max);
                        if (z4) {
                            pl.f3(new fn3(rn3Var, i37, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            rn3Var.g(i37);
                        }
                    } else {
                        rn3Var.g(i37);
                        rn3Var.p(i38, max);
                    }
                    vi3 vi3Var = rn3Var.q0;
                    if (vi3Var != null) {
                        pl.r(vi3Var);
                    }
                    if (!z4) {
                        rn3Var.n0 = false;
                        return;
                    }
                    rn3Var.n0 = true;
                    vi3 vi3Var2 = new vi3(rn3Var, view2, b2);
                    rn3Var.q0 = vi3Var2;
                    pl.f3(vi3Var2, 400L);
                    return;
                }
                return;
            case 21:
                s2a s2aVar = (s2a) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = s2aVar.t0;
                if (i39 == s2aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    s2aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    s2aVar.x = messages_messages.next_rate;
                    s2aVar.E = str4;
                    ah7.s1(i40).k4(messages_messages.users, false);
                    ah7.s1(i40).d4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        s2aVar.y.add(new u87(i40, messages_messages.messages.get(i41), false, true));
                    }
                    bl3 bl3Var = s2aVar.V;
                    if (bl3Var != null) {
                        bl3Var.d(s2aVar.E0 > 0, true);
                    }
                    s2aVar.f();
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
                sl3 sl3Var = (sl3) this.e;
                String str5 = LaunchActivity.C1;
                es7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (ah7.s1(launchActivity.P).C(bundle, sl3Var, null, null)) {
                    launchActivity.u0(new cw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ft6(lc9 lc9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = lc9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ ft6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ft6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ft6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ ft6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
