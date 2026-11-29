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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ er6(int i, ArrayList arrayList, HashMap hashMap, rfc rfcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = rfcVar;
    }

    private final void a() {
        so4 so4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        rfc rfcVar = (rfc) this.d;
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
                    arrayList.add(Long.valueOf(fh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            so4Var = new so4(eVar, i, arrayList);
        } else {
            so4Var = new so4(eVar, i, null);
        }
        so4Var.w2 = rfcVar;
        eVar.showDialog(so4Var);
    }

    private final void b() {
        m55 m55Var = (m55) this.c;
        y1d y1dVar = (y1d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (m55Var.c(y1dVar, i)) {
            m55Var.f(str);
            return;
        }
        m55Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void c() {
        JSONArray optJSONArray;
        l55 l55Var = (l55) this.c;
        y1d y1dVar = (y1d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        m55 m55Var = l55Var.c;
        if (m55Var.c(y1dVar, this.b)) {
            c cVar = m55Var.c;
            String str = m55Var.b;
            e14 e14Var = m55Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                um8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                m55Var.d(sb.toString());
                m55Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                m55Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(m55Var.f, jSONObject.optString("id"))) {
                    m55Var.e = true;
                    m55Var.j = 0;
                    m55Var.l = SystemClock.elapsedRealtime();
                    hm.r(m55Var.o);
                    hm.r(e14Var);
                    hm.d3(e14Var, 15000L);
                    m55Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                m55Var.d("received pong");
                m55Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!m55Var.e) {
                m55Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    m55Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = um8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                m55Var.d(p.toString());
                if (!"transactions".equals(optString2)) {
                    cVar.U(jSONObject);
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
                        cVar.U(jSONObject2);
                    } catch (JSONException unused) {
                        m55Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d() {
        long B1;
        kf5 kf5Var = (kf5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        kf5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            hm.c3(new d85(kf5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = nd6.D0().S0(lowerCase, true, false);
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
                B1 = s67.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User Y1 = ye7.t1(kf5Var.x.a).Y1(Long.valueOf(B1));
            if (!nec.D(Y1)) {
                String lowerCase2 = nec.r(Y1).toLowerCase();
                String S02 = nd6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || mk9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || mk9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = nec.p(Y1);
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
        hm.c3(new d85(kf5Var, i, arrayList2, b));
    }

    private final void e() {
        xg5 xg5Var = (xg5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = xg5Var.Q;
        ArrayList arrayList = xg5Var.R;
        if (this.b == xg5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            xg5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    xg5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    xg5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                xg5Var.c0 = messages_messages.next_rate;
                ye7.t1(i).k4(messages_messages.users, false);
                ye7.t1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    s67 s67Var = new s67(i, messages_messages.messages.get(i2), false, true);
                    s67Var.J5(str, true);
                    arrayList.add(s67Var);
                }
                xg5Var.Y = arrayList.size() >= xg5Var.Z;
                xg5Var.X();
            } else {
                xg5Var.Y = true;
                xg5Var.Z = arrayList.size();
            }
            xg5Var.O(true);
            if (isEmpty) {
                ((yz9) xg5Var).f0.w0.g1(0, 0);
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
        ns1 ns1Var;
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
                iu6 iu6Var = (iu6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    iu6Var.c0[i5] = tL_messages_archivedStickers.count;
                    ye7.t1(iu6Var.currentAccount).X3.edit().putInt(mk9.k(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    iu6Var.getNotificationCenter().k(89, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                ye7 ye7Var = (ye7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                ye7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                cs7 cs7Var = ye7Var.getNotificationsController().h0;
                cs7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.c(new n40((Object) cs7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    ye7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        ye7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ye7Var.getNotificationCenter().k(44, new Object[0]);
                }
                ye7Var.b1.k(user.id, userFull2);
                long j2 = user.id;
                zj6 zj6Var = ye7Var.U4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) zj6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = nec.q(userFull2);
                    if (!nec.d(requirementToContact, q)) {
                        if (q == null) {
                            zj6Var.l(j2);
                        } else {
                            zj6Var.k(j2, q);
                        }
                        z = true;
                        ye7Var.j4.M(user.id);
                        e0b.v(ye7Var.currentAccount, false).N(userFull2);
                        ye7Var.h1.remove(Long.valueOf(user.id));
                        ye7Var.i1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + nec.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        ye7Var.k4(arrayList, false);
                        ye7Var.getMessagesStorage().n1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + nec.p(userFull2.user))) {
                            i = 2;
                            ye7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            ye7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            ye7Var.getNotificationCenter().k(67, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        op7 notificationCenter = ye7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(68, objArr);
                        if (z) {
                            ye7Var.getNotificationCenter().k(op7.j3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) ye7Var.R.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    ye7Var.i5(null);
                                    ye7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    ye7Var.getNotificationCenter().k(3, new Object[0]);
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
                ye7Var.j4.M(user.id);
                e0b.v(ye7Var.currentAccount, false).N(userFull2);
                ye7Var.h1.remove(Long.valueOf(user.id));
                ye7Var.i1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + nec.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                ye7Var.k4(arrayList2, false);
                ye7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + nec.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    ye7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                op7 notificationCenter2 = ye7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(68, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) ye7Var.R.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                pm5 pm5Var = (pm5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                om5 om5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) bq1.m(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (pm5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                s57 s57Var = new s57(r12, true, r12, om5Var);
                                actionBarLayout.f0 = s57Var;
                                s57Var.L = true;
                                s57 s57Var2 = new s57(1, true, r12, om5Var);
                                actionBarLayout.g0 = s57Var2;
                                s57Var2.L = true;
                            }
                            xv1 xv1Var = pm5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) om5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) om5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, xv1Var.k(i14, r12));
                            }
                        }
                        ArrayList<csb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof my0) {
                            actionBarLayout.c(((my0) dialog2).S());
                        }
                        if (i12 == 0) {
                            if (pm5Var.h != null) {
                                xv1 xv1Var2 = pm5Var.m;
                                if (xv1Var2 != null) {
                                    actionBarLayout.f0(xv1Var2);
                                }
                                pm5Var.h.run();
                            }
                            xv1 xv1Var3 = pm5Var.m;
                            actionBarLayout.p0 = r12;
                            actionBarLayout.q0 = xv1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(brb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = xv1Var3 != null ? xv1Var3.h(i15) : brb.w0(null, i15, true);
                                            int i16 = actionBarLayout.l0[i15];
                                            if (h != i16 && ActionBarLayout.x(i15, i16, h)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i17 = actionBarLayout.p0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.n0[i17] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i17] = h;
                                                actionBarLayout.p0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Exception e) {
                                        fd4.g(e, true);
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
                        if (dialog3 instanceof my0) {
                            actionBarLayout.a(((my0) dialog3).S());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!pm5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (pm5Var.d) {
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
                        rv1 rv1Var = pm5Var.j;
                        if (rv1Var != null) {
                            rv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = brb.a;
                    brb.mm = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    rv1 rv1Var2 = pm5Var.i;
                    if (rv1Var2 != null) {
                        rv1Var2.run();
                    }
                    uv1 uv1Var = pm5Var.k;
                    actionBarLayout.h0 = uv1Var;
                    if (uv1Var != null) {
                        xv1 xv1Var4 = uv1Var.a;
                        xv1Var4.G.A0.invalidate();
                        xv1Var4.t.K = 0.0f;
                        xv1Var4.u.K = 0.0f;
                        xv1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, pm5Var, b2));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(pm5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ev evVar = (ev) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                evVar.a(0, false);
                jk.c0(i20, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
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
                    oVar.v0[0].b.j1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                ve6 ve6Var = (ve6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ve6Var.f;
                if (i22 == ve6Var.s) {
                    ve6Var.w = false;
                    ve6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    oh0 oh0Var = ve6Var.n;
                    if (oh0Var != null) {
                        oh0Var.b();
                    }
                    ve6Var.f();
                    return;
                }
                return;
            case 6:
                hm.c3(new bu6(this.c, this.e, (Object) nh7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                hm.c3(new bu6((Object) nh7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                qw0 qw0Var = (qw0) this.c;
                int i23 = this.b;
                mw0 mw0Var = (mw0) this.d;
                ow0 ow0Var = (ow0) this.e;
                jaa.B(qw0Var.N).q0(haa.g(aec.h(qw0Var.N).f(), qw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    qw0.t(i23, mw0Var, ow0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 9:
                ea1 ea1Var = (ea1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    ye7.t1(i24).k4(tL_users_userFull.users, false);
                    ye7.t1(i24).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                aoc.m(user2, false, userFull3 != null && userFull3.video_calls_available, ea1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                zv1 zv1Var = (zv1) this.c;
                zv1Var.getNotificationCenter().k(57, Long.valueOf(zv1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(zv1Var.g5));
                zv1Var.P3 = null;
                return;
            case 12:
                zv1 zv1Var2 = (zv1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                zv1 zv1Var3 = (zv1) this.e;
                zv1Var2.getClass();
                if (zArr[0] || i25 != zv1Var2.gd || !zv1Var2.U3 || zv1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                hm.d3(new go1(zv1Var2, (byte) 23), 200L);
                zv1Var2.presentFragment(zv1Var3);
                if (!zv1Var2.Y7() || zv1Var3.hideKeyboardOnShow() || (ns1Var = zv1Var3.a0) == null || ns1Var.getEditField() == null) {
                    return;
                }
                zv1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                zv1 zv1Var4 = (zv1) this.c;
                nh7 nh7Var = (nh7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    nh7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    nh7Var.p(e3, true);
                }
                zv1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                y32 y32Var = (y32) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                c42 c42Var = y32Var.n;
                fv fvVar = c42Var.s;
                if (i27 == y32Var.h) {
                    if (i27 != -1) {
                        aa9 adapter = fvVar.getAdapter();
                        y32 y32Var2 = c42Var.G;
                        if (adapter != y32Var2) {
                            fvVar.setAdapter(y32Var2);
                        }
                    }
                    y32Var.d = arrayList7;
                    y32Var.e = arrayList8;
                    y32Var.f();
                    return;
                }
                return;
            case 15:
                e72 e72Var = (e72) this.c;
                d72 d72Var = (d72) this.d;
                lq6 lq6Var = (lq6) this.e;
                int i28 = this.b;
                f72 f72Var = e72Var.Q;
                ValueAnimator valueAnimator = f72Var.M;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                f72Var.K = null;
                e72Var.H = 0.0f;
                e72Var.f(d72Var, lq6Var, i28);
                e72Var.j();
                e72Var.i(f72Var.Q, false);
                return;
            case 16:
                jk.D(((bw5) this.c).e, (wqb) this.d, new wh(this.b, (md2) this.e, b));
                return;
            case 17:
                rw2 rw2Var = (rw2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = rw2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    rw2Var.getMessagesController().k4(privacyrules.users, false);
                    rw2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            rw2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            rw2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            rw2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            rw2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            rw2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            rw2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            rw2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            rw2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            rw2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            rw2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            rw2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            rw2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            rw2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            rw2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                rw2Var.getNotificationCenter().k(48, new Object[0]);
                return;
            case 18:
                xx2 xx2Var = (xx2) this.c;
                u99 u99Var = (u99) this.d;
                int i30 = this.b;
                wqb wqbVar = (wqb) this.e;
                if (xx2Var.j != null) {
                    u99Var.setOnItemClickListener((i99) null);
                    u99Var.requestDisallowInterceptTouchEvent(true);
                    xx2Var.j = null;
                    xx2Var.m(hm.W(u99Var.getContext()));
                    xx2Var.i = false;
                    View view = xx2Var.h;
                    if (view instanceof t5b) {
                        t5b t5bVar = (t5b) view;
                        TLRPC.Document sticker = t5bVar.getSticker();
                        caa stickerPath = t5bVar.getStickerPath();
                        String V = s67.V(t5bVar.getSticker(), null, Integer.valueOf(xx2Var.r));
                        vx2 vx2Var = xx2Var.l;
                        xx2Var.j(sticker, stickerPath, V, vx2Var != null ? vx2Var.F(false) : null, null, i30, t5bVar.E, t5bVar.getParentObject(), xx2Var.c0, 0);
                        t5bVar.setScaled(true);
                    } else if (view instanceof q5b) {
                        q5b q5bVar = (q5b) view;
                        TLRPC.Document sticker2 = q5bVar.getSticker();
                        vx2 vx2Var2 = xx2Var.l;
                        xx2Var.j(sticker2, null, null, vx2Var2 != null ? vx2Var2.F(false) : null, null, i30, false, q5bVar.getParentObject(), wqbVar, 0);
                        q5bVar.setScaled(true);
                        xx2Var.i = q5bVar.h;
                    } else if (view instanceof by2) {
                        by2 by2Var = (by2) view;
                        TLRPC.Document document2 = by2Var.getDocument();
                        vx2 vx2Var3 = xx2Var.l;
                        xx2Var.j(document2, null, null, vx2Var3 != null ? vx2Var3.F(true) : null, by2Var.getBotInlineResult(), i30, false, by2Var.getBotInlineResult() != null ? by2Var.getInlineBot() : by2Var.getParentObject(), wqbVar, 0);
                        if (i30 != 1 || xx2Var.m) {
                            by2Var.setScaled(true);
                        }
                    } else if (view instanceof jz3) {
                        TLRPC.Document document3 = ((jz3) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            xx2Var.j(document3, null, s67.V(document3, null, Integer.valueOf(xx2Var.r)), null, null, i30, false, null, wqbVar, 0);
                        }
                    } else if (view instanceof c34) {
                        hn span = ((c34) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = wm.e(xx2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            xx2Var.j(document, null, s67.V(document, null, Integer.valueOf(xx2Var.r)), null, null, i30, false, null, wqbVar, 0);
                        }
                    } else {
                        if (!(view instanceof zhb)) {
                            return;
                        }
                        Drawable drawable2 = ((zhb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof wm ? ((wm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            xx2Var.j(document5, null, s67.V(document5, null, Integer.valueOf(xx2Var.r)), null, null, i30, false, null, wqbVar, 0);
                        }
                    }
                    try {
                        xx2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    vx2 vx2Var4 = xx2Var.l;
                    if (vx2Var4 != null) {
                        vx2Var4.r();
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
                    hm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                an3 an3Var = (an3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                h75 h75Var = (h75) this.e;
                ArrayList arrayList10 = an3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - an3Var.o0 >= 300) {
                    an3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = an3Var.b();
                    boolean z3 = an3Var.H0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    hd3 hd3Var = an3Var.j0;
                    if (hd3Var != null) {
                        hd3Var.c = (int) (z4 ? 45L : 200L);
                        hd3Var.d = (int) (z4 ? 80L : 200L);
                        hd3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    an3Var.H0 = !z3;
                    h75Var.setRightTextMargin(16);
                    String M0 = nd6.M0(an3Var.H0 ? 2131745035 : 2131745036, null);
                    boolean z5 = an3Var.H0;
                    sj sjVar = h75Var.b;
                    sjVar.c(M0, true, z5);
                    sjVar.setVisibility(0);
                    an3Var.p0 = null;
                    View view2 = (View) h75Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!an3Var.H0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.S(childAt) == i34) {
                                    an3Var.p0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (an3Var.H0) {
                        an3Var.q(i37, max);
                        if (z4) {
                            hm.d3(new om3(an3Var, i36, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            an3Var.g(i36);
                        }
                    } else {
                        an3Var.g(i36);
                        an3Var.p(i37, max);
                    }
                    ye3 ye3Var = an3Var.q0;
                    if (ye3Var != null) {
                        hm.r(ye3Var);
                    }
                    if (!z4) {
                        an3Var.n0 = false;
                        return;
                    }
                    an3Var.n0 = true;
                    ye3 ye3Var2 = new ye3(an3Var, view2, (byte) 10);
                    an3Var.q0 = ye3Var2;
                    hm.d3(ye3Var2, 400L);
                    return;
                }
                return;
            case 21:
                a0a a0aVar = (a0a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = a0aVar.t0;
                if (i38 == a0aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    a0aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    a0aVar.x = messages_messages.next_rate;
                    a0aVar.E = str4;
                    ye7.t1(i39).k4(messages_messages.users, false);
                    ye7.t1(i39).d4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        a0aVar.y.add(new s67(i39, messages_messages.messages.get(i40), false, true));
                    }
                    jk3 jk3Var = a0aVar.V;
                    if (jk3Var != null) {
                        jk3Var.d(a0aVar.E0 > 0, true);
                    }
                    a0aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (so3) this.d, (String) this.e, (byte[]) this.c);
                return;
            case 23:
                mb4 mb4Var = (mb4) this.c;
                int i41 = this.b;
                cb4 cb4Var = (cb4) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (i41 == mb4Var.k && mb4Var.f && cb4Var != null) {
                    cb4Var.run();
                }
                mb4Var.a(i41, -5, arrayList11);
                return;
            case 24:
                a();
                return;
            case 25:
                b();
                return;
            case 26:
                c();
                return;
            case 27:
                d();
                return;
            case 28:
                e();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i42 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                bl3 bl3Var = (bl3) this.e;
                String str5 = LaunchActivity.C1;
                op7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (ye7.t1(launchActivity.P).C(bundle, bl3Var, null, null)) {
                    launchActivity.u0(new zv1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ er6(t99 t99Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = t99Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ er6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ er6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ er6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ er6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
