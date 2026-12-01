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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ls6(int i, ArrayList arrayList, HashMap hashMap, shc shcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = shcVar;
    }

    private final void a() {
        hc4 hc4Var = (hc4) this.c;
        xb4 xb4Var = (xb4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = hc4Var.k;
        int i2 = this.b;
        if (i2 == i && hc4Var.f && xb4Var != null) {
            xb4Var.run();
        }
        hc4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        pp4 pp4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        shc shcVar = (shc) this.d;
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
                    arrayList.add(Long.valueOf(bh3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            pp4Var = new pp4(eVar, i, arrayList);
        } else {
            pp4Var = new pp4(eVar, i, null);
        }
        pp4Var.s2 = shcVar;
        eVar.showDialog(pp4Var);
    }

    private final void c() {
        s65 s65Var = (s65) this.c;
        i4d i4dVar = (i4d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (s65Var.c(i4dVar, i)) {
            s65Var.f(str);
            return;
        }
        s65Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        r65 r65Var = (r65) this.c;
        i4d i4dVar = (i4d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        s65 s65Var = r65Var.c;
        if (s65Var.c(i4dVar, this.b)) {
            c cVar = s65Var.c;
            String str = s65Var.b;
            mv3 mv3Var = s65Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                yo8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                s65Var.d(sb.toString());
                s65Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                s65Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(s65Var.f, jSONObject.optString("id"))) {
                    s65Var.e = true;
                    s65Var.j = 0;
                    s65Var.l = SystemClock.elapsedRealtime();
                    gl.r(s65Var.o);
                    gl.r(mv3Var);
                    gl.e3(mv3Var, 15000L);
                    s65Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                s65Var.d("received pong");
                s65Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!s65Var.e) {
                s65Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    s65Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = yo8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                s65Var.d(p.toString());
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
                        s65Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long B1;
        rg5 rg5Var = (rg5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        rg5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            gl.d3(new k95(rg5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = ve6.D0().S0(lowerCase, true, false);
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
                B1 = a87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = fg7.s1(rg5Var.x.a).X1(Long.valueOf(B1));
            if (!ogc.D(X1)) {
                String lowerCase2 = ogc.r(X1).toLowerCase();
                String S02 = ve6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || mm9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || mm9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = ogc.p(X1);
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
        gl.d3(new k95(rg5Var, i, arrayList2, b));
    }

    private final void f() {
        ei5 ei5Var = (ei5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = ei5Var.Q;
        ArrayList arrayList = ei5Var.R;
        if (this.b == ei5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            ei5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    ei5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    ei5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                ei5Var.c0 = messages_messages.next_rate;
                fg7.s1(i).j4(messages_messages.users, false);
                fg7.s1(i).c4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    a87 a87Var = new a87(i, messages_messages.messages.get(i2), false, true);
                    a87Var.J5(str, true);
                    arrayList.add(a87Var);
                }
                ei5Var.Y = arrayList.size() >= ei5Var.Z;
                ei5Var.X();
            } else {
                ei5Var.Y = true;
                ei5Var.Z = arrayList.size();
            }
            ei5Var.O(true);
            if (isEmpty) {
                ((z1a) ei5Var).f0.w0.g1(0, 0);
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
        as1 as1Var;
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
                ov6 ov6Var = (ov6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    ov6Var.c0[i5] = tL_messages_archivedStickers.count;
                    fg7.s1(ov6Var.currentAccount).X3.edit().putInt(mm9.j(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    ov6Var.getNotificationCenter().k(89, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                fg7 fg7Var = (fg7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                fg7Var.F4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                du7 du7Var = fg7Var.getNotificationsController().h0;
                du7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.c(new x30((Object) du7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    fg7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        fg7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    fg7Var.getNotificationCenter().k(44, new Object[0]);
                }
                fg7Var.b1.k(user.id, userFull2);
                long j2 = user.id;
                gl6 gl6Var = fg7Var.T4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) gl6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = ogc.q(userFull2);
                    if (!ogc.d(requirementToContact, q)) {
                        if (q == null) {
                            gl6Var.l(j2);
                        } else {
                            gl6Var.k(j2, q);
                        }
                        z = true;
                        fg7Var.j4.M(user.id);
                        i2b.v(fg7Var.currentAccount, false).N(userFull2);
                        fg7Var.h1.remove(Long.valueOf(user.id));
                        fg7Var.i1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + ogc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        fg7Var.j4(arrayList, false);
                        fg7Var.getMessagesStorage().n1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + ogc.p(userFull2.user))) {
                            i = 2;
                            fg7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            fg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            fg7Var.getNotificationCenter().k(67, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        nr7 notificationCenter = fg7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(68, objArr);
                        if (z) {
                            fg7Var.getNotificationCenter().k(nr7.j3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) fg7Var.R.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    fg7Var.h5(null);
                                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    fg7Var.getNotificationCenter().k(3, new Object[0]);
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
                fg7Var.j4.M(user.id);
                i2b.v(fg7Var.currentAccount, false).N(userFull2);
                fg7Var.h1.remove(Long.valueOf(user.id));
                fg7Var.i1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + ogc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                fg7Var.j4(arrayList2, false);
                fg7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + ogc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    fg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                nr7 notificationCenter2 = fg7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(68, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) fg7Var.R.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                wn5 wn5Var = (wn5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                vn5 vn5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) pp1.m(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (wn5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                z67 z67Var = new z67(r13, true, r13, vn5Var);
                                actionBarLayout.f0 = z67Var;
                                z67Var.L = true;
                                z67 z67Var2 = new z67(1, true, r13, vn5Var);
                                actionBarLayout.g0 = z67Var2;
                                z67Var2.L = true;
                            }
                            mv1 mv1Var = wn5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) vn5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) vn5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, mv1Var.a(i14, r13));
                            }
                        }
                        ArrayList<cub> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof yx0) {
                            actionBarLayout.c(((yx0) dialog2).P());
                        } else if (dialog2 instanceof jy) {
                            actionBarLayout.c(((jy) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (wn5Var.h != null) {
                                mv1 mv1Var2 = wn5Var.m;
                                if (mv1Var2 != null) {
                                    actionBarLayout.f0(mv1Var2);
                                }
                                wn5Var.h.run();
                            }
                            mv1 mv1Var3 = wn5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = mv1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(ctb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int i16 = mv1Var3 != null ? mv1Var3.i(i15) : ctb.w0(null, i15, true);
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
                                        ae4.g(e, true);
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
                        if (dialog3 instanceof yx0) {
                            actionBarLayout.a(((yx0) dialog3).P());
                        } else if (dialog3 instanceof jy) {
                            actionBarLayout.a(((jy) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r13 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!wn5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i19 = 0; i19 < size; i19++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i19);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (wn5Var.d) {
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
                        gv1 gv1Var = wn5Var.j;
                        if (gv1Var != null) {
                            gv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i20 = ctb.a;
                    ctb.mm = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    gv1 gv1Var2 = wn5Var.i;
                    if (gv1Var2 != null) {
                        gv1Var2.run();
                    }
                    jv1 jv1Var = wn5Var.k;
                    actionBarLayout.h0 = jv1Var;
                    if (jv1Var != null) {
                        mv1 mv1Var4 = jv1Var.a;
                        mv1Var4.G.A0.invalidate();
                        mv1Var4.t.K = 0.0f;
                        mv1Var4.u.K = 0.0f;
                        mv1Var4.t(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, wn5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(wn5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                du duVar = (du) this.c;
                int i21 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                duVar.a(0, false);
                ij.c0(i21, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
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
                dg6 dg6Var = (dg6) this.c;
                int i23 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = dg6Var.f;
                if (i23 == dg6Var.s) {
                    dg6Var.w = false;
                    dg6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yg0 yg0Var = dg6Var.n;
                    if (yg0Var != null) {
                        yg0Var.b();
                    }
                    dg6Var.f();
                    return;
                }
                return;
            case 6:
                gl.d3(new hv6(this.c, this.e, (Object) vi7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                gl.d3(new hv6((Object) vi7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                cw0 cw0Var = (cw0) this.c;
                int i24 = this.b;
                yv0 yv0Var = (yv0) this.d;
                aw0 aw0Var = (aw0) this.e;
                nca.B(cw0Var.N).q0(lca.g(bgc.h(cw0Var.N).f(), cw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    cw0.t(i24, yv0Var, aw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 9:
                q91 q91Var = (q91) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i25 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    fg7.s1(i25).j4(tL_users_userFull.users, false);
                    fg7.s1(i25).c4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                dqc.m(user2, false, userFull3 != null && userFull3.video_calls_available, q91Var.getParentActivity(), userFull3, k5.a(i25));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                ov1 ov1Var = (ov1) this.c;
                ov1Var.getNotificationCenter().k(57, Long.valueOf(ov1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(ov1Var.g5));
                ov1Var.P3 = null;
                return;
            case 12:
                ov1 ov1Var2 = (ov1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i26 = this.b;
                ov1 ov1Var3 = (ov1) this.e;
                ov1Var2.getClass();
                if (zArr[0] || i26 != ov1Var2.hd || !ov1Var2.U3 || ov1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                gl.e3(new un1(ov1Var2, (byte) 23), 200L);
                ov1Var2.presentFragment(ov1Var3);
                if (!ov1Var2.W7() || ov1Var3.hideKeyboardOnShow() || (as1Var = ov1Var3.a0) == null || as1Var.getEditField() == null) {
                    return;
                }
                ov1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                ov1 ov1Var4 = (ov1) this.c;
                vi7 vi7Var = (vi7) this.d;
                int i27 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i27;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    vi7Var.V(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    vi7Var.p(e3, true);
                }
                ov1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                s32 s32Var = (s32) this.c;
                int i28 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                w32 w32Var = s32Var.n;
                eu euVar = w32Var.L;
                if (i28 == s32Var.h) {
                    if (i28 != -1) {
                        bc9 adapter = euVar.getAdapter();
                        s32 s32Var2 = w32Var.R;
                        if (adapter != s32Var2) {
                            euVar.setAdapter(s32Var2);
                        }
                    }
                    s32Var.d = arrayList7;
                    s32Var.e = arrayList8;
                    s32Var.f();
                    return;
                }
                return;
            case 15:
                b72 b72Var = (b72) this.c;
                a72 a72Var = (a72) this.d;
                sr6 sr6Var = (sr6) this.e;
                int i29 = this.b;
                c72 c72Var = b72Var.Q;
                ValueAnimator valueAnimator = c72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                c72Var.V = null;
                b72Var.H = 0.0f;
                b72Var.f(a72Var, sr6Var, i29);
                b72Var.j();
                b72Var.i(c72Var.e0, false);
                return;
            case 16:
                ij.D(((ix5) this.c).e, (ysb) this.d, new vg(this.b, (jd2) this.e, b));
                return;
            case 17:
                pw2 pw2Var = (pw2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i30 = this.b;
                int[] iArr6 = pw2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    pw2Var.getMessagesController().j4(privacyrules.users, false);
                    pw2Var.getMessagesController().c4(privacyrules.chats, false);
                    switch (i30) {
                        case 0:
                            pw2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            pw2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            pw2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            pw2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            pw2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            pw2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            pw2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            pw2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            pw2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            pw2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            pw2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            pw2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            pw2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            pw2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i30] = 2;
                } else {
                    iArr6[i30] = 0;
                }
                pw2Var.getNotificationCenter().k(48, new Object[0]);
                return;
            case 18:
                vx2 vx2Var = (vx2) this.c;
                tb9 tb9Var = (tb9) this.d;
                int i31 = this.b;
                ysb ysbVar = (ysb) this.e;
                if (vx2Var.j != null) {
                    tb9Var.setOnItemClickListener((hb9) null);
                    tb9Var.requestDisallowInterceptTouchEvent(true);
                    vx2Var.j = null;
                    vx2Var.m(gl.X(tb9Var.getContext()));
                    vx2Var.i = false;
                    View view = vx2Var.h;
                    if (view instanceof x7b) {
                        x7b x7bVar = (x7b) view;
                        TLRPC.Document sticker = x7bVar.getSticker();
                        gca stickerPath = x7bVar.getStickerPath();
                        String V = a87.V(x7bVar.getSticker(), null, Integer.valueOf(vx2Var.r));
                        tx2 tx2Var = vx2Var.l;
                        vx2Var.j(sticker, stickerPath, V, tx2Var != null ? tx2Var.D(false) : null, null, i31, x7bVar.E, x7bVar.getParentObject(), vx2Var.c0, 0);
                        x7bVar.setScaled(true);
                    } else if (view instanceof u7b) {
                        u7b u7bVar = (u7b) view;
                        TLRPC.Document sticker2 = u7bVar.getSticker();
                        tx2 tx2Var2 = vx2Var.l;
                        vx2Var.j(sticker2, null, null, tx2Var2 != null ? tx2Var2.D(false) : null, null, i31, false, u7bVar.getParentObject(), ysbVar, 0);
                        u7bVar.setScaled(true);
                        vx2Var.i = u7bVar.h;
                    } else if (view instanceof zx2) {
                        zx2 zx2Var = (zx2) view;
                        TLRPC.Document document2 = zx2Var.getDocument();
                        tx2 tx2Var3 = vx2Var.l;
                        vx2Var.j(document2, null, null, tx2Var3 != null ? tx2Var3.D(true) : null, zx2Var.getBotInlineResult(), i31, false, zx2Var.getBotInlineResult() != null ? zx2Var.getInlineBot() : zx2Var.getParentObject(), ysbVar, 0);
                        if (i31 != 1 || vx2Var.m) {
                            zx2Var.setScaled(true);
                        }
                    } else if (view instanceof nz3) {
                        TLRPC.Document document3 = ((nz3) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            vx2Var.j(document3, null, a87.V(document3, null, Integer.valueOf(vx2Var.r)), null, null, i31, false, null, ysbVar, 0);
                        }
                    } else if (view instanceof g34) {
                        gm span = ((g34) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = vl.e(vx2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            vx2Var.j(document, null, a87.V(document, null, Integer.valueOf(vx2Var.r)), null, null, i31, false, null, ysbVar, 0);
                        }
                    } else {
                        if (!(view instanceof bkb)) {
                            return;
                        }
                        Drawable drawable2 = ((bkb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof vl ? ((vl) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            vx2Var.j(document5, null, a87.V(document5, null, Integer.valueOf(vx2Var.r)), null, null, i31, false, null, ysbVar, 0);
                        }
                    }
                    try {
                        vx2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    tx2 tx2Var4 = vx2Var.l;
                    if (tx2Var4 != null) {
                        tx2Var4.q();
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
                    gl.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i32).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                ym3 ym3Var = (ym3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i33 = this.b;
                n85 n85Var = (n85) this.e;
                ArrayList arrayList10 = ym3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - ym3Var.o0 >= 300) {
                    ym3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i34 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = ym3Var.b();
                    boolean z3 = ym3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i34) + i33) + 1;
                    fd3 fd3Var = ym3Var.j0;
                    if (fd3Var != null) {
                        fd3Var.c = (int) (z4 ? 45L : 200L);
                        fd3Var.d = (int) (z4 ? 80L : 200L);
                        fd3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    ym3Var.H0 = !z3;
                    n85Var.setRightTextMargin(16);
                    String M0 = ve6.M0(ym3Var.H0 ? 2131745059 : 2131745060, null);
                    boolean z5 = ym3Var.H0;
                    ri riVar = n85Var.b;
                    riVar.c(M0, true, z5);
                    riVar.setVisibility(0);
                    ym3Var.p0 = null;
                    View view2 = (View) n85Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i35 = (!ym3Var.H0 ? i33 + min2 : i34 + i33) + 1;
                        int i36 = 0;
                        while (true) {
                            if (i36 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i36);
                                if (RecyclerView.S(childAt) == i35) {
                                    ym3Var.p0 = childAt;
                                } else {
                                    i36++;
                                }
                            }
                        }
                    }
                    int i37 = i33 + min2;
                    int i38 = i37 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (ym3Var.H0) {
                        ym3Var.q(i38, max);
                        if (z4) {
                            gl.e3(new lm3(ym3Var, i37, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            ym3Var.g(i37);
                        }
                    } else {
                        ym3Var.g(i37);
                        ym3Var.p(i38, max);
                    }
                    bi3 bi3Var = ym3Var.q0;
                    if (bi3Var != null) {
                        gl.r(bi3Var);
                    }
                    if (!z4) {
                        ym3Var.n0 = false;
                        return;
                    }
                    ym3Var.n0 = true;
                    bi3 bi3Var2 = new bi3(ym3Var, view2, b2);
                    ym3Var.q0 = bi3Var2;
                    gl.e3(bi3Var2, 400L);
                    return;
                }
                return;
            case 21:
                ym3 ym3Var2 = (ym3) this.c;
                int i39 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i40 = ym3Var2.t0;
                if (i39 == ym3Var2.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    ym3Var2.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    ym3Var2.x = messages_messages.next_rate;
                    ym3Var2.E = str4;
                    fg7.s1(i40).j4(messages_messages.users, false);
                    fg7.s1(i40).c4(messages_messages.chats, false);
                    for (int i41 = 0; i41 < messages_messages.messages.size(); i41++) {
                        ym3Var2.y.add(new a87(i40, messages_messages.messages.get(i41), false, true));
                    }
                    hk3 hk3Var = ym3Var2.V;
                    if (hk3Var != null) {
                        hk3Var.d(ym3Var2.E0 > 0, true);
                    }
                    ym3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (so3) this.d, (String) this.e, (byte[]) this.c);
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
                yk3 yk3Var = (yk3) this.e;
                String str5 = LaunchActivity.C1;
                nr7.f(i42).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (fg7.s1(launchActivity.P).C(bundle, yk3Var, null, null)) {
                    launchActivity.u0(new ov1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ls6(sb9 sb9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = sb9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ ls6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ls6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ls6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ ls6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
