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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nr6(int i, ArrayList arrayList, HashMap hashMap, ngc ngcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = ngcVar;
    }

    private final void a() {
        so4 so4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        ngc ngcVar = (ngc) this.d;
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
                    arrayList.add(Long.valueOf(ig3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            so4Var = new so4(eVar, i, arrayList);
        } else {
            so4Var = new so4(eVar, i, null);
        }
        so4Var.w2 = ngcVar;
        eVar.showDialog(so4Var);
    }

    private final void b() {
        u55 u55Var = (u55) this.c;
        f3d f3dVar = (f3d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (u55Var.c(f3dVar, i)) {
            u55Var.f(str);
            return;
        }
        u55Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void c() {
        JSONArray optJSONArray;
        t55 t55Var = (t55) this.c;
        f3d f3dVar = (f3d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        u55 u55Var = t55Var.c;
        if (u55Var.c(f3dVar, this.b)) {
            c cVar = u55Var.c;
            String str = u55Var.b;
            l04 l04Var = u55Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                tn8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                u55Var.d(sb.toString());
                u55Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                u55Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(u55Var.f, jSONObject.optString("id"))) {
                    u55Var.e = true;
                    u55Var.j = 0;
                    u55Var.l = SystemClock.elapsedRealtime();
                    hl.r(u55Var.o);
                    hl.r(l04Var);
                    hl.e3(l04Var, 15000L);
                    u55Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                u55Var.d("received pong");
                u55Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!u55Var.e) {
                u55Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    u55Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = tn8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                u55Var.d(p.toString());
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
                        u55Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d() {
        long B1;
        tf5 tf5Var = (tf5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        tf5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            hl.d3(new m85(tf5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = xd6.D0().S0(lowerCase, true, false);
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
                B1 = a77.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = ef7.s1(tf5Var.x.a).X1(Long.valueOf(B1));
            if (!jfc.D(X1)) {
                String lowerCase2 = jfc.r(X1).toLowerCase();
                String S02 = xd6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || jl9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || jl9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = jfc.p(X1);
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
        hl.d3(new m85(tf5Var, i, arrayList2, b));
    }

    private final void e() {
        gh5 gh5Var = (gh5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = gh5Var.Q;
        ArrayList arrayList = gh5Var.R;
        if (this.b == gh5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            gh5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    gh5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    gh5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                gh5Var.c0 = messages_messages.next_rate;
                ef7.s1(i).j4(messages_messages.users, false);
                ef7.s1(i).c4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    a77 a77Var = new a77(i, messages_messages.messages.get(i2), false, true);
                    a77Var.J5(str, true);
                    arrayList.add(a77Var);
                }
                gh5Var.Y = arrayList.size() >= gh5Var.Z;
                gh5Var.X();
            } else {
                gh5Var.Y = true;
                gh5Var.Z = arrayList.size();
            }
            gh5Var.O(true);
            if (isEmpty) {
                ((x0a) gh5Var).f0.w0.g1(0, 0);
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
        pr1 pr1Var;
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
                qu6 qu6Var = (qu6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    qu6Var.c0[i5] = tL_messages_archivedStickers.count;
                    ef7.s1(qu6Var.currentAccount).X3.edit().putInt(jl9.j(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    qu6Var.getNotificationCenter().k(89, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                ef7 ef7Var = (ef7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = ef7Var.x0;
                ef7Var.F4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                zs7 zs7Var = ef7Var.getNotificationsController().h0;
                zs7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.c(new n30((Object) zs7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    ef7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        ef7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ef7Var.getNotificationCenter().k(44, new Object[0]);
                }
                ef7Var.b1.k(user.id, userFull2);
                long j2 = user.id;
                ik6 ik6Var = ef7Var.T4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) ik6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = jfc.q(userFull2);
                    if (!jfc.d(requirementToContact, q)) {
                        if (q == null) {
                            ik6Var.l(j2);
                        } else {
                            ik6Var.k(j2, q);
                        }
                        z = true;
                        ef7Var.j4.M(user.id);
                        e1b.v(ef7Var.currentAccount, false).N(userFull2);
                        ef7Var.h1.remove(Long.valueOf(user.id));
                        ef7Var.i1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + jfc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        ef7Var.j4(arrayList, false);
                        ef7Var.getMessagesStorage().n1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + jfc.p(userFull2.user))) {
                            i = 2;
                            ef7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            ef7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            ef7Var.getNotificationCenter().k(67, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        lq7 notificationCenter = ef7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(68, objArr);
                        if (z) {
                            ef7Var.getNotificationCenter().k(lq7.j3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) ef7Var.R.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    ef7Var.h5(null);
                                    ef7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    ef7Var.getNotificationCenter().k(3, new Object[0]);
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
                ef7Var.j4.M(user.id);
                e1b.v(ef7Var.currentAccount, false).N(userFull2);
                ef7Var.h1.remove(Long.valueOf(user.id));
                ef7Var.i1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + jfc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                ef7Var.j4(arrayList2, false);
                ef7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + jfc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    ef7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                lq7 notificationCenter2 = ef7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(68, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) ef7Var.R.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                ym5 ym5Var = (ym5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                xm5 xm5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) dp1.m(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (ym5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                a67 a67Var = new a67(r12, true, r12, xm5Var);
                                actionBarLayout.f0 = a67Var;
                                a67Var.L = true;
                                a67 a67Var2 = new a67(1, true, r12, xm5Var);
                                actionBarLayout.g0 = a67Var2;
                                a67Var2.L = true;
                            }
                            av1 av1Var = ym5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) xm5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) xm5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, av1Var.k(i14, r12));
                            }
                        }
                        ArrayList<xsb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof nx0) {
                            actionBarLayout.c(((nx0) dialog2).S());
                        }
                        if (i12 == 0) {
                            if (ym5Var.h != null) {
                                av1 av1Var2 = ym5Var.m;
                                if (av1Var2 != null) {
                                    actionBarLayout.f0(av1Var2);
                                }
                                ym5Var.h.run();
                            }
                            av1 av1Var3 = ym5Var.m;
                            actionBarLayout.p0 = r12;
                            actionBarLayout.q0 = av1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(xrb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = av1Var3 != null ? av1Var3.h(i15) : xrb.w0(null, i15, true);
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
                                        ed4.g(e, true);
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
                        if (dialog3 instanceof nx0) {
                            actionBarLayout.a(((nx0) dialog3).S());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!ym5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (ym5Var.d) {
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
                        uu1 uu1Var = ym5Var.j;
                        if (uu1Var != null) {
                            uu1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = xrb.a;
                    xrb.mm = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    uu1 uu1Var2 = ym5Var.i;
                    if (uu1Var2 != null) {
                        uu1Var2.run();
                    }
                    xu1 xu1Var = ym5Var.k;
                    actionBarLayout.h0 = xu1Var;
                    if (xu1Var != null) {
                        av1 av1Var4 = xu1Var.a;
                        av1Var4.G.A0.invalidate();
                        av1Var4.t.K = 0.0f;
                        av1Var4.u.K = 0.0f;
                        av1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, ym5Var, b2));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(ym5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                eu euVar = (eu) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                euVar.a(0, false);
                jj.c0(i20, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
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
                    oVar.v0[0].b.k1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                ff6 ff6Var = (ff6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ff6Var.f;
                if (i22 == ff6Var.s) {
                    ff6Var.w = false;
                    ff6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ng0 ng0Var = ff6Var.n;
                    if (ng0Var != null) {
                        ng0Var.b();
                    }
                    ff6Var.f();
                    return;
                }
                return;
            case 6:
                hl.d3(new ju6(this.c, this.e, (Object) uh7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                hl.d3(new ju6((Object) uh7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                rv0 rv0Var = (rv0) this.c;
                int i23 = this.b;
                nv0 nv0Var = (nv0) this.d;
                pv0 pv0Var = (pv0) this.e;
                kba.B(rv0Var.N).q0(iba.g(wec.h(rv0Var.N).f(), rv0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    rv0.t(i23, nv0Var, pv0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 9:
                e91 e91Var = (e91) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    ef7.s1(i24).j4(tL_users_userFull.users, false);
                    ef7.s1(i24).c4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                yoc.m(user2, false, userFull3 != null && userFull3.video_calls_available, e91Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                cv1 cv1Var = (cv1) this.c;
                cv1Var.getNotificationCenter().k(57, Long.valueOf(cv1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(cv1Var.g5));
                cv1Var.P3 = null;
                return;
            case 12:
                cv1 cv1Var2 = (cv1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                cv1 cv1Var3 = (cv1) this.e;
                cv1Var2.getClass();
                if (zArr[0] || i25 != cv1Var2.hd || !cv1Var2.U3 || cv1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                hl.e3(new in1(cv1Var2, (byte) 23), 200L);
                cv1Var2.presentFragment(cv1Var3);
                if (!cv1Var2.W7() || cv1Var3.hideKeyboardOnShow() || (pr1Var = cv1Var3.a0) == null || pr1Var.getEditField() == null) {
                    return;
                }
                cv1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                cv1 cv1Var4 = (cv1) this.c;
                uh7 uh7Var = (uh7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    uh7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    uh7Var.p(e3, true);
                }
                cv1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                c32 c32Var = (c32) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                g32 g32Var = c32Var.n;
                fu fuVar = g32Var.s;
                if (i27 == c32Var.h) {
                    if (i27 != -1) {
                        xa9 adapter = fuVar.getAdapter();
                        c32 c32Var2 = g32Var.G;
                        if (adapter != c32Var2) {
                            fuVar.setAdapter(c32Var2);
                        }
                    }
                    c32Var.d = arrayList7;
                    c32Var.e = arrayList8;
                    c32Var.f();
                    return;
                }
                return;
            case 15:
                i62 i62Var = (i62) this.c;
                h62 h62Var = (h62) this.d;
                uq6 uq6Var = (uq6) this.e;
                int i28 = this.b;
                j62 j62Var = i62Var.Q;
                ValueAnimator valueAnimator = j62Var.M;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                j62Var.K = null;
                i62Var.H = 0.0f;
                i62Var.f(h62Var, uq6Var, i28);
                i62Var.j();
                i62Var.i(j62Var.Q, false);
                return;
            case 16:
                jj.D(((jw5) this.c).e, (trb) this.d, new wg(this.b, (qc2) this.e, b));
                return;
            case 17:
                wv2 wv2Var = (wv2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = wv2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    wv2Var.getMessagesController().j4(privacyrules.users, false);
                    wv2Var.getMessagesController().c4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            wv2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            wv2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            wv2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            wv2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            wv2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            wv2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            wv2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            wv2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            wv2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            wv2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            wv2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            wv2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            wv2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            wv2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                wv2Var.getNotificationCenter().k(48, new Object[0]);
                return;
            case 18:
                cx2 cx2Var = (cx2) this.c;
                ra9 ra9Var = (ra9) this.d;
                int i30 = this.b;
                trb trbVar = (trb) this.e;
                if (cx2Var.j != null) {
                    ra9Var.setOnItemClickListener((fa9) null);
                    ra9Var.requestDisallowInterceptTouchEvent(true);
                    cx2Var.j = null;
                    cx2Var.m(hl.X(ra9Var.getContext()));
                    cx2Var.i = false;
                    View view = cx2Var.h;
                    if (view instanceof s6b) {
                        s6b s6bVar = (s6b) view;
                        TLRPC.Document sticker = s6bVar.getSticker();
                        dba stickerPath = s6bVar.getStickerPath();
                        String V = a77.V(s6bVar.getSticker(), null, Integer.valueOf(cx2Var.r));
                        ax2 ax2Var = cx2Var.l;
                        cx2Var.j(sticker, stickerPath, V, ax2Var != null ? ax2Var.E(false) : null, null, i30, s6bVar.E, s6bVar.getParentObject(), cx2Var.c0, 0);
                        s6bVar.setScaled(true);
                    } else if (view instanceof p6b) {
                        p6b p6bVar = (p6b) view;
                        TLRPC.Document sticker2 = p6bVar.getSticker();
                        ax2 ax2Var2 = cx2Var.l;
                        cx2Var.j(sticker2, null, null, ax2Var2 != null ? ax2Var2.E(false) : null, null, i30, false, p6bVar.getParentObject(), trbVar, 0);
                        p6bVar.setScaled(true);
                        cx2Var.i = p6bVar.h;
                    } else if (view instanceof gx2) {
                        gx2 gx2Var = (gx2) view;
                        TLRPC.Document document2 = gx2Var.getDocument();
                        ax2 ax2Var3 = cx2Var.l;
                        cx2Var.j(document2, null, null, ax2Var3 != null ? ax2Var3.E(true) : null, gx2Var.getBotInlineResult(), i30, false, gx2Var.getBotInlineResult() != null ? gx2Var.getInlineBot() : gx2Var.getParentObject(), trbVar, 0);
                        if (i30 != 1 || cx2Var.m) {
                            gx2Var.setScaled(true);
                        }
                    } else if (view instanceof qy3) {
                        TLRPC.Document document3 = ((qy3) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            cx2Var.j(document3, null, a77.V(document3, null, Integer.valueOf(cx2Var.r)), null, null, i30, false, null, trbVar, 0);
                        }
                    } else if (view instanceof j24) {
                        hm span = ((j24) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = wl.e(cx2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            cx2Var.j(document, null, a77.V(document, null, Integer.valueOf(cx2Var.r)), null, null, i30, false, null, trbVar, 0);
                        }
                    } else {
                        if (!(view instanceof wib)) {
                            return;
                        }
                        Drawable drawable2 = ((wib) view).b;
                        TLRPC.Document document5 = drawable2 instanceof wl ? ((wl) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            cx2Var.j(document5, null, a77.V(document5, null, Integer.valueOf(cx2Var.r)), null, null, i30, false, null, trbVar, 0);
                        }
                    }
                    try {
                        cx2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    ax2 ax2Var4 = cx2Var.l;
                    if (ax2Var4 != null) {
                        ax2Var4.q();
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
                    hl.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                fm3 fm3Var = (fm3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                p75 p75Var = (p75) this.e;
                ArrayList arrayList10 = fm3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - fm3Var.o0 >= 300) {
                    fm3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = fm3Var.b();
                    boolean z3 = fm3Var.H0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    lc3 lc3Var = fm3Var.j0;
                    if (lc3Var != null) {
                        lc3Var.c = (int) (z4 ? 45L : 200L);
                        lc3Var.d = (int) (z4 ? 80L : 200L);
                        lc3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    fm3Var.H0 = !z3;
                    p75Var.setRightTextMargin(16);
                    String M0 = xd6.M0(fm3Var.H0 ? 2131745059 : 2131745060, null);
                    boolean z5 = fm3Var.H0;
                    si siVar = p75Var.b;
                    siVar.c(M0, true, z5);
                    siVar.setVisibility(0);
                    fm3Var.p0 = null;
                    View view2 = (View) p75Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!fm3Var.H0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.S(childAt) == i34) {
                                    fm3Var.p0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (fm3Var.H0) {
                        fm3Var.q(i37, max);
                        if (z4) {
                            hl.e3(new tl3(fm3Var, i36, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            fm3Var.g(i36);
                        }
                    } else {
                        fm3Var.g(i36);
                        fm3Var.p(i37, max);
                    }
                    ie3 ie3Var = fm3Var.q0;
                    if (ie3Var != null) {
                        hl.r(ie3Var);
                    }
                    if (!z4) {
                        fm3Var.n0 = false;
                        return;
                    }
                    fm3Var.n0 = true;
                    ie3 ie3Var2 = new ie3(fm3Var, view2, (byte) 9);
                    fm3Var.q0 = ie3Var2;
                    hl.e3(ie3Var2, 400L);
                    return;
                }
                return;
            case 21:
                z0a z0aVar = (z0a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = z0aVar.t0;
                if (i38 == z0aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    z0aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    z0aVar.x = messages_messages.next_rate;
                    z0aVar.E = str4;
                    ef7.s1(i39).j4(messages_messages.users, false);
                    ef7.s1(i39).c4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        z0aVar.y.add(new a77(i39, messages_messages.messages.get(i40), false, true));
                    }
                    oj3 oj3Var = z0aVar.V;
                    if (oj3Var != null) {
                        oj3Var.d(z0aVar.E0 > 0, true);
                    }
                    z0aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (yn3) this.d, (String) this.e, (byte[]) this.c);
                return;
            case 23:
                lb4 lb4Var = (lb4) this.c;
                int i41 = this.b;
                bb4 bb4Var = (bb4) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (i41 == lb4Var.k && lb4Var.f && bb4Var != null) {
                    bb4Var.run();
                }
                lb4Var.a(i41, -5, arrayList11);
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
                gk3 gk3Var = (gk3) this.e;
                String str5 = LaunchActivity.C1;
                lq7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (ef7.s1(launchActivity.P).C(bundle, gk3Var, null, null)) {
                    launchActivity.u0(new cv1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ nr6(qa9 qa9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = qa9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ nr6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ nr6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ nr6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ nr6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
