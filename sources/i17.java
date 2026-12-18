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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i17(int i, ArrayList arrayList, HashMap hashMap, yvc yvcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = yvcVar;
    }

    private final void a() {
        vh4 vh4Var = (vh4) this.c;
        lh4 lh4Var = (lh4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = vh4Var.k;
        int i2 = this.b;
        if (i2 == i && vh4Var.f && lh4Var != null) {
            lh4Var.run();
        }
        vh4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        jv4 jv4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        yvc yvcVar = (yvc) this.d;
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
                    arrayList.add(Long.valueOf(gl3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            jv4Var = new jv4(eVar, i, arrayList);
        } else {
            jv4Var = new jv4(eVar, i, null);
        }
        jv4Var.v2 = yvcVar;
        eVar.showDialog(jv4Var);
    }

    private final void c() {
        pe5 pe5Var = (pe5) this.c;
        ekd ekdVar = (ekd) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (pe5Var.c(ekdVar, i)) {
            pe5Var.f(str);
            return;
        }
        pe5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        oe5 oe5Var = (oe5) this.c;
        ekd ekdVar = (ekd) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        pe5 pe5Var = oe5Var.c;
        if (pe5Var.c(ekdVar, this.b)) {
            c cVar = pe5Var.c;
            String str = pe5Var.b;
            rz3 rz3Var = pe5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                wz8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                pe5Var.d(sb.toString());
                pe5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                pe5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(pe5Var.f, jSONObject.optString("id"))) {
                    pe5Var.e = true;
                    pe5Var.j = 0;
                    pe5Var.l = SystemClock.elapsedRealtime();
                    cm.r(pe5Var.o);
                    cm.r(rz3Var);
                    cm.g3(rz3Var, 15000L);
                    pe5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                pe5Var.d("received pong");
                pe5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!pe5Var.e) {
                pe5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    pe5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = wz8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                pe5Var.d(p.toString());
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
                        pe5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        vo5 vo5Var = (vo5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        vo5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            cm.f3(new rh5(vo5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = on6.D0().S0(lowerCase, true, false);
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
                C1 = ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = ep7.s1(vo5Var.x.a).X1(Long.valueOf(C1));
            if (!muc.D(X1)) {
                String lowerCase2 = muc.r(X1).toLowerCase();
                String S02 = on6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || le9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || le9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = muc.p(X1);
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
        cm.f3(new rh5(vo5Var, i, arrayList2, b));
    }

    private final void f() {
        iq5 iq5Var = (iq5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = iq5Var.T;
        ArrayList arrayList = iq5Var.U;
        if (this.b == iq5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            iq5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    iq5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    iq5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                iq5Var.f0 = messages_messages.next_rate;
                ep7.s1(i).k4(messages_messages.users, false);
                ep7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    ug7 ug7Var = new ug7(i, messages_messages.messages.get(i2), false, true);
                    ug7Var.R5(str, true);
                    arrayList.add(ug7Var);
                }
                iq5Var.b0 = arrayList.size() >= iq5Var.c0;
                iq5Var.X();
            } else {
                iq5Var.b0 = true;
                iq5Var.c0 = arrayList.size();
            }
            iq5Var.O(true);
            if (isEmpty) {
                ((uda) iq5Var).i0.z0.g1(0, 0);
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
        ot1 ot1Var;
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
                l47 l47Var = (l47) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    l47Var.f0[i5] = tL_messages_archivedStickers.count;
                    ep7.s1(l47Var.currentAccount).c4.edit().putInt(le9.l(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    l47Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                ep7 ep7Var = (ep7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                ep7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                h48 h48Var = ep7Var.getNotificationsController().k0;
                h48Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new g50((Object) h48Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    ep7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        ep7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ep7Var.getNotificationCenter().k(46, new Object[0]);
                }
                ep7Var.g1.k(user.id, userFull2);
                long j2 = user.id;
                cu6 cu6Var = ep7Var.a5;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) cu6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = muc.q(userFull2);
                    if (!muc.d(requirementToContact, q)) {
                        if (q == null) {
                            cu6Var.l(j2);
                        } else {
                            cu6Var.k(j2, q);
                        }
                        z = true;
                        ep7Var.o4.N(user.id);
                        afb.v(ep7Var.currentAccount, false).N(userFull2);
                        ep7Var.m1.remove(Long.valueOf(user.id));
                        ep7Var.n1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + muc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        ep7Var.k4(arrayList, false);
                        ep7Var.getMessagesStorage().q1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + muc.p(userFull2.user))) {
                            i = 2;
                            ep7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            ep7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            ep7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        v18 notificationCenter = ep7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            ep7Var.getNotificationCenter().k(v18.l3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) ep7Var.W.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    ep7Var.i5(null);
                                    ep7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    ep7Var.getNotificationCenter().k(3, new Object[0]);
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
                ep7Var.o4.N(user.id);
                afb.v(ep7Var.currentAccount, false).N(userFull2);
                ep7Var.m1.remove(Long.valueOf(user.id));
                ep7Var.n1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + muc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                ep7Var.k4(arrayList2, false);
                ep7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + muc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    ep7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                v18 notificationCenter2 = ep7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) ep7Var.W.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                zv5 zv5Var = (zv5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                yv5 yv5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) fr1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (zv5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                sf7 sf7Var = new sf7(r12, true, r12, yv5Var);
                                actionBarLayout.i0 = sf7Var;
                                sf7Var.L = true;
                                sf7 sf7Var2 = new sf7(1, true, r12, yv5Var);
                                actionBarLayout.j0 = sf7Var2;
                                sf7Var2.L = true;
                            }
                            xw1 xw1Var = zv5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) yv5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) yv5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, xw1Var.l(i14, r12));
                            }
                        }
                        ArrayList<o7c> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof jz0) {
                            actionBarLayout.c(((jz0) dialog2).N());
                        } else if (dialog2 instanceof mz) {
                            actionBarLayout.c(((mz) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (zv5Var.h != null) {
                                xw1 xw1Var2 = zv5Var.m;
                                if (xw1Var2 != null) {
                                    actionBarLayout.e0(xw1Var2);
                                }
                                zv5Var.h.run();
                            }
                            xw1 xw1Var3 = zv5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = xw1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(j6c.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int i16 = xw1Var3 != null ? xw1Var3.i(i15) : j6c.v0(null, i15, true);
                                            int i17 = actionBarLayout.o0[i15];
                                            if (i16 != i17 && ActionBarLayout.w(i15, i17, i16)) {
                                                int[] iArr5 = actionBarLayout.p0;
                                                int i18 = actionBarLayout.s0;
                                                iArr5[i18] = i15;
                                                actionBarLayout.q0[i18] = actionBarLayout.o0[i15];
                                                actionBarLayout.r0[i18] = i16;
                                                actionBarLayout.s0 = i18 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Throwable th) {
                                        actionBarLayout.o0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    actionBarLayout.s0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.o0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof jz0) {
                            actionBarLayout.a(((jz0) dialog3).N());
                        } else if (dialog3 instanceof mz) {
                            actionBarLayout.a(((mz) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!zv5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (zv5Var.d) {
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
                        rw1 rw1Var = zv5Var.j;
                        if (rw1Var != null) {
                            rw1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i20 = j6c.a;
                    j6c.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    rw1 rw1Var2 = zv5Var.i;
                    if (rw1Var2 != null) {
                        rw1Var2.run();
                    }
                    uw1 uw1Var = zv5Var.k;
                    actionBarLayout.k0 = uw1Var;
                    if (uw1Var != null) {
                        xw1 xw1Var4 = uw1Var.a;
                        xw1Var4.z.D0.invalidate();
                        xw1Var4.m.K = 0.0f;
                        xw1Var4.n.K = 0.0f;
                        xw1Var4.u(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, zv5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(zv5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                dv dvVar = (dv) this.c;
                int i21 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                dvVar.a(0, false);
                ek.c0(i21, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i22 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i22 == oVar.b1) {
                    oVar.b0(true);
                    oVar.I = arrayList3;
                    oVar.J = str2;
                    oVar.y0[0].c.H.clear();
                    oVar.y0[0].b.m1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                xo6 xo6Var = (xo6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = xo6Var.f;
                if (i23 == xo6Var.s) {
                    xo6Var.w = false;
                    xo6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ji0 ji0Var = xo6Var.n;
                    if (ji0Var != null) {
                        ji0Var.b();
                    }
                    xo6Var.f();
                    return;
                }
                return;
            case 6:
                cm.f3(new e47(this.c, this.e, (Object) sr7.a0(this.b).k0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                cm.f3(new e47((Object) sr7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                nx0 nx0Var = (nx0) this.c;
                int i24 = this.b;
                ix0 ix0Var = (ix0) this.d;
                kx0 kx0Var = (kx0) this.e;
                noa.B(nx0Var.Q).q0(loa.g(ztc.h(nx0Var.Q).f(), nx0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    nx0.t(i24, ix0Var, kx0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 9:
                hb1 hb1Var = (hb1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    ep7.s1(i25).k4(tL_users_userFull.users, false);
                    ep7.s1(i25).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                u5d.m(user2, false, userFull3 != null && userFull3.video_calls_available, hb1Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                zw1 zw1Var = (zw1) this.c;
                zw1Var.getNotificationCenter().k(59, Long.valueOf(zw1Var.o6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(zw1Var.j5));
                zw1Var.S3 = null;
                return;
            case 12:
                zw1 zw1Var2 = (zw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                zw1 zw1Var3 = (zw1) this.e;
                zw1Var2.getClass();
                if (zArr[0] || i26 != zw1Var2.td || !zw1Var2.X3 || zw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                cm.g3(new jp1(zw1Var2, (byte) 25), 200L);
                zw1Var2.presentFragment(zw1Var3);
                if (!zw1Var2.b8() || zw1Var3.hideKeyboardOnShow() || (ot1Var = zw1Var3.d0) == null || ot1Var.getEditField() == null) {
                    return;
                }
                zw1Var3.d0.getEditField().requestFocus();
                return;
            case 13:
                zw1 zw1Var4 = (zw1) this.c;
                sr7 sr7Var = (sr7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    sr7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    sr7Var.p(e3, true);
                }
                zw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                m52 m52Var = (m52) this.c;
                int i28 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                q52 q52Var = m52Var.n;
                ev evVar = q52Var.O;
                if (i28 == m52Var.h) {
                    if (i28 != -1) {
                        gn9 adapter = evVar.getAdapter();
                        m52 m52Var2 = q52Var.U;
                        if (adapter != m52Var2) {
                            evVar.setAdapter(m52Var2);
                        }
                    }
                    m52Var.d = arrayList7;
                    m52Var.e = arrayList8;
                    m52Var.f();
                    return;
                }
                return;
            case 15:
                x82 x82Var = (x82) this.c;
                w82 w82Var = (w82) this.d;
                p07 p07Var = (p07) this.e;
                int i29 = this.b;
                y82 y82Var = x82Var.T;
                ValueAnimator valueAnimator = y82Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                y82Var.b0 = null;
                x82Var.K = 0.0f;
                x82Var.f(w82Var, p07Var, i29);
                x82Var.j();
                x82Var.i(y82Var.h0, false);
                return;
            case 16:
                ek.D(((y56) this.c).e, (f6c) this.d, new rh(this.b, (nf2) this.e, b));
                return;
            case 17:
                gz2 gz2Var = (gz2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = gz2Var.M;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    gz2Var.getMessagesController().k4(privacyrules.users, false);
                    gz2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i30) {
                        case 0:
                            gz2Var.N = privacyrules.rules;
                            break;
                        case 1:
                            gz2Var.O = privacyrules.rules;
                            break;
                        case 2:
                            gz2Var.P = privacyrules.rules;
                            break;
                        case 3:
                            gz2Var.Q = privacyrules.rules;
                            break;
                        case 4:
                            gz2Var.R = privacyrules.rules;
                            break;
                        case 5:
                            gz2Var.U = privacyrules.rules;
                            break;
                        case 6:
                            gz2Var.V = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            gz2Var.W = privacyrules.rules;
                            break;
                        case 8:
                            gz2Var.X = privacyrules.rules;
                            break;
                        case 9:
                            gz2Var.S = privacyrules.rules;
                            break;
                        case 11:
                            gz2Var.Y = privacyrules.rules;
                            break;
                        case 12:
                            gz2Var.Z = privacyrules.rules;
                            break;
                        case 13:
                            gz2Var.a0 = privacyrules.rules;
                            break;
                        case 14:
                            gz2Var.T = privacyrules.rules;
                            break;
                    }
                    iArr6[i30] = 2;
                } else {
                    iArr6[i30] = 0;
                }
                gz2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                n03 n03Var = (n03) this.c;
                bn9 bn9Var = (bn9) this.d;
                int i31 = this.b;
                f6c f6cVar = (f6c) this.e;
                if (n03Var.j != null) {
                    bn9Var.setOnItemClickListener((pm9) null);
                    bn9Var.requestDisallowInterceptTouchEvent(true);
                    n03Var.j = null;
                    n03Var.m(cm.X(bn9Var.getContext()));
                    n03Var.i = false;
                    View view = n03Var.h;
                    if (view instanceof pkb) {
                        pkb pkbVar = (pkb) view;
                        TLRPC.Document sticker = pkbVar.getSticker();
                        goa stickerPath = pkbVar.getStickerPath();
                        String V = ug7.V(pkbVar.getSticker(), null, Integer.valueOf(n03Var.r));
                        l03 l03Var = n03Var.l;
                        n03Var.j(sticker, stickerPath, V, l03Var != null ? l03Var.I(false) : null, null, i31, pkbVar.H, pkbVar.getParentObject(), n03Var.c0, 0);
                        pkbVar.setScaled(true);
                    } else if (view instanceof mkb) {
                        mkb mkbVar = (mkb) view;
                        TLRPC.Document sticker2 = mkbVar.getSticker();
                        l03 l03Var2 = n03Var.l;
                        n03Var.j(sticker2, null, null, l03Var2 != null ? l03Var2.I(false) : null, null, i31, false, mkbVar.getParentObject(), f6cVar, 0);
                        mkbVar.setScaled(true);
                        n03Var.i = mkbVar.h;
                    } else if (view instanceof r03) {
                        r03 r03Var = (r03) view;
                        TLRPC.Document document2 = r03Var.getDocument();
                        l03 l03Var3 = n03Var.l;
                        n03Var.j(document2, null, null, l03Var3 != null ? l03Var3.I(true) : null, r03Var.getBotInlineResult(), i31, false, r03Var.getBotInlineResult() != null ? r03Var.getInlineBot() : r03Var.getParentObject(), f6cVar, 0);
                        if (i31 != 1 || n03Var.m) {
                            r03Var.setScaled(true);
                        }
                    } else if (view instanceof a44) {
                        TLRPC.Document document3 = ((a44) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            n03Var.j(document3, null, ug7.V(document3, null, Integer.valueOf(n03Var.r)), null, null, i31, false, null, f6cVar, 0);
                        }
                    } else if (view instanceof r74) {
                        cn span = ((r74) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = rm.e(n03Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            n03Var.j(document, null, ug7.V(document, null, Integer.valueOf(n03Var.r)), null, null, i31, false, null, f6cVar, 0);
                        }
                    } else {
                        if (!(view instanceof fxb)) {
                            return;
                        }
                        Drawable drawable2 = ((fxb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof rm ? ((rm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            n03Var.j(document5, null, ug7.V(document5, null, Integer.valueOf(n03Var.r)), null, null, i31, false, null, f6cVar, 0);
                        }
                    }
                    try {
                        n03Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    l03 l03Var4 = n03Var.l;
                    if (l03Var4 != null) {
                        l03Var4.v();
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
                    cm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i32).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                ar3 ar3Var = (ar3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i33 = this.b;
                og5 og5Var = (og5) this.e;
                ArrayList arrayList10 = ar3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - ar3Var.r0 >= 300) {
                    ar3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i34 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = ar3Var.b();
                    boolean z3 = ar3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i34) + i33) + 1;
                    pg3 pg3Var = ar3Var.m0;
                    if (pg3Var != null) {
                        pg3Var.c = (int) (z4 ? 45L : 200L);
                        pg3Var.d = (int) (z4 ? 80L : 200L);
                        pg3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    ar3Var.K0 = !z3;
                    og5Var.setRightTextMargin(16);
                    String M0 = on6.M0(ar3Var.K0 ? 2131744937 : 2131744938, null);
                    boolean z5 = ar3Var.K0;
                    nj njVar = og5Var.b;
                    njVar.c(M0, true, z5);
                    njVar.setVisibility(0);
                    ar3Var.s0 = null;
                    View view2 = (View) og5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i35 = (!ar3Var.K0 ? i33 + min2 : i34 + i33) + 1;
                        int i36 = 0;
                        while (true) {
                            if (i36 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i36);
                                if (RecyclerView.U(childAt) == i35) {
                                    ar3Var.s0 = childAt;
                                } else {
                                    i36++;
                                }
                            }
                        }
                    }
                    int i37 = i33 + min2;
                    int i38 = i37 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (ar3Var.K0) {
                        ar3Var.q(i38, max);
                        if (z4) {
                            cm.g3(new k43(ar3Var, i37, b2), 350L);
                        } else {
                            ar3Var.g(i37);
                        }
                    } else {
                        ar3Var.g(i37);
                        ar3Var.p(i38, max);
                    }
                    gj3 gj3Var = ar3Var.t0;
                    if (gj3Var != null) {
                        cm.r(gj3Var);
                    }
                    if (!z4) {
                        ar3Var.q0 = false;
                        return;
                    }
                    ar3Var.q0 = true;
                    gj3 gj3Var2 = new gj3(ar3Var, view2, (byte) 9);
                    ar3Var.t0 = gj3Var2;
                    cm.g3(gj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                ar3 ar3Var2 = (ar3) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = ar3Var2.w0;
                if (i39 == ar3Var2.h0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    ar3Var2.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    ar3Var2.x = messages_messages.next_rate;
                    ar3Var2.H = str4;
                    ep7.s1(i40).k4(messages_messages.users, false);
                    ep7.s1(i40).d4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        ar3Var2.y.add(new ug7(i40, messages_messages.messages.get(i41), false, true));
                    }
                    ko3 ko3Var = ar3Var2.Y;
                    if (ko3Var != null) {
                        ko3Var.d(ar3Var2.H0 > 0, true);
                    }
                    ar3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (xs3) this.d, (String) this.e, (byte[]) this.c);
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
                bp3 bp3Var = (bp3) this.e;
                String str5 = LaunchActivity.G1;
                v18.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (ep7.s1(launchActivity.S).C(bundle, bp3Var, null, null)) {
                    launchActivity.u0(new zw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ i17(an9 an9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = an9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ i17(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ i17(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ i17(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ i17(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
