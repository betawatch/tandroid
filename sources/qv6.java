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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qv6(int i, ArrayList arrayList, HashMap hashMap, d8f d8fVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = d8fVar;
    }

    private final void a() {
        af4 af4Var = (af4) this.c;
        pe4 pe4Var = (pe4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = af4Var.k;
        int i2 = this.b;
        if (i2 == i && af4Var.f && pe4Var != null) {
            pe4Var.run();
        }
        af4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        is4 is4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        d8f d8fVar = (d8f) this.d;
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
                    arrayList.add(Long.valueOf(fj3.n((cic) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            is4Var = new is4(eVar, i, arrayList);
        } else {
            is4Var = new is4(eVar, i, null);
        }
        is4Var.v2 = d8fVar;
        eVar.showDialog(is4Var);
    }

    private final void c() {
        nb5 nb5Var = (nb5) this.c;
        jwf jwfVar = (jwf) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (nb5Var.c(jwfVar, i)) {
            nb5Var.f(str);
            return;
        }
        nb5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        mb5 mb5Var = (mb5) this.c;
        jwf jwfVar = (jwf) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        nb5 nb5Var = mb5Var.c;
        if (nb5Var.c(jwfVar, this.b)) {
            c cVar = nb5Var.c;
            String str = nb5Var.b;
            qu3 qu3Var = nb5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                vs8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                nb5Var.d(sb.toString());
                nb5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                nb5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(nb5Var.f, jSONObject.optString("id"))) {
                    nb5Var.e = true;
                    nb5Var.j = 0;
                    nb5Var.l = SystemClock.elapsedRealtime();
                    nm.r(nb5Var.o);
                    nm.r(qu3Var);
                    nm.i3(qu3Var, 15000L);
                    nb5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                nb5Var.d("received pong");
                nb5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!nb5Var.e) {
                nb5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    nb5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = vs8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                nb5Var.d(p.toString());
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
                        nb5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long G1;
        fk5 fk5Var = (fk5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        fk5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            nm.h3(new lb5(fk5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = ki6.D0().S0(lowerCase, true, false);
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
                G1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            qzc b2 = gj7.w1(fk5Var.x.a).b2(Long.valueOf(G1));
            if (!n6f.D(b2)) {
                String lowerCase2 = n6f.r(b2).toLowerCase();
                String S02 = ki6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || g59.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || g59.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = n6f.p(b2);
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
        nm.h3(new lb5(fk5Var, i, arrayList2, b));
    }

    private final void f() {
        sl5 sl5Var = (sl5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = sl5Var.T;
        ArrayList arrayList = sl5Var.U;
        if (this.b == sl5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            sl5Var.Y = false;
            if (tLObject instanceof pcd) {
                pcd pcdVar = (pcd) tLObject;
                if (pcdVar instanceof rcd) {
                    sl5Var.c0 = ((rcd) pcdVar).messages.size();
                } else if (pcdVar instanceof tcd) {
                    sl5Var.c0 = ((tcd) pcdVar).count;
                }
                sl5Var.f0 = pcdVar.next_rate;
                gj7.w1(i).q4(pcdVar.users, false);
                gj7.w1(i).j4(pcdVar.chats, false);
                for (int i2 = 0; i2 < pcdVar.messages.size(); i2++) {
                    xa7 xa7Var = new xa7(i, pcdVar.messages.get(i2), false, true);
                    xa7Var.Z5(str, true);
                    arrayList.add(xa7Var);
                }
                sl5Var.b0 = arrayList.size() >= sl5Var.c0;
                sl5Var.X();
            } else {
                sl5Var.b0 = true;
                sl5Var.c0 = arrayList.size();
            }
            sl5Var.O(true);
            if (isEmpty) {
                ((g5a) sl5Var).i0.z0.g1(0, 0);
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
        oqb oqbVar;
        int i2;
        int i3;
        yxb yxbVar;
        e eVar;
        int[] iArr;
        rs1 rs1Var;
        TLRPC.Document document;
        byte b = 5;
        int i4 = 2;
        rzc rzcVar = null;
        r10 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                sy6 sy6Var = (sy6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    bad badVar = (bad) tLObject;
                    sy6Var.f0[i5] = badVar.count;
                    gj7.w1(sy6Var.currentAccount).c4.edit().putInt(emb.j(i5, "archivedStickersCount"), badVar.count).commit();
                    sy6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                gj7 gj7Var = (gj7) this.c;
                rzc rzcVar2 = (rzc) this.d;
                qzc qzcVar = (qzc) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                gj7Var.M4(rzcVar2.user.id, rzcVar2.settings);
                long j = qzcVar.id;
                hic hicVar = rzcVar2.notify_settings;
                ly7 ly7Var = gj7Var.getNotificationsController().k0;
                ly7Var.getClass();
                if (hicVar != null) {
                    Utilities.e.b(new p50((Object) ly7Var, j, 0L, (Object) hicVar, (byte) 12));
                }
                oqb oqbVar2 = rzcVar2.bot_info;
                if (oqbVar2 instanceof pqb) {
                    oqbVar2.user_id = qzcVar.id;
                    gj7Var.getMediaDataController().I1(qzcVar.id, rzcVar2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(qzcVar.id);
                if (rzcVar2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(qzcVar.id, 1);
                        gj7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    gj7Var.getNotificationCenter().k(46, new Object[0]);
                }
                gj7Var.g1.k(qzcVar.id, rzcVar2);
                long j2 = qzcVar.id;
                xo6 xo6Var = gj7Var.b5;
                slc slcVar = (slc) xo6Var.f(j2);
                if (slcVar != null) {
                    slc q = n6f.q(rzcVar2);
                    if (!n6f.d(slcVar, q)) {
                        if (q == null) {
                            xo6Var.l(j2);
                        } else {
                            xo6Var.k(j2, q);
                        }
                        z = true;
                        gj7Var.o4.O(qzcVar.id);
                        o5b.v(gj7Var.currentAccount, false).N(rzcVar2);
                        gj7Var.m1.remove(Long.valueOf(qzcVar.id));
                        gj7Var.n1.put(qzcVar.id, System.currentTimeMillis());
                        str = qzcVar.first_name + qzcVar.last_name + n6f.p(qzcVar);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(rzcVar2.user);
                        gj7Var.q4(arrayList, false);
                        gj7Var.getMessagesStorage().r1(arrayList, null, false, true);
                        if (str.equals(rzcVar2.user.first_name + rzcVar2.user.last_name + n6f.p(rzcVar2.user))) {
                            i = 2;
                            gj7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = rzcVar2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            gj7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        oqbVar = rzcVar2.bot_info;
                        if (oqbVar instanceof pqb) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            oqbVar.user_id = rzcVar2.id;
                            i3 = 0;
                            i2 = 2;
                            gj7Var.getNotificationCenter().k(69, rzcVar2.bot_info, Integer.valueOf(i6), Long.valueOf(qzcVar.id));
                        }
                        yv7 notificationCenter = gj7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(qzcVar.id);
                        objArr[1] = rzcVar2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            gj7Var.getNotificationCenter().k(yv7.o3, new Object[i3]);
                        }
                        yxbVar = (yxb) gj7Var.W.f(qzcVar.id);
                        if (yxbVar == null) {
                            if ((rzcVar2.flags & 2048) != 0) {
                                int i7 = yxbVar.folder_id;
                                int i8 = rzcVar2.folder_id;
                                if (i7 != i8) {
                                    yxbVar.folder_id = i8;
                                    gj7Var.o5(null);
                                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((rzcVar2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = yxbVar.ttl_period;
                                int i10 = rzcVar2.ttl_period;
                                if (i9 != i10) {
                                    yxbVar.ttl_period = i10;
                                    gj7Var.getNotificationCenter().k(3, new Object[0]);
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
                gj7Var.o4.O(qzcVar.id);
                o5b.v(gj7Var.currentAccount, false).N(rzcVar2);
                gj7Var.m1.remove(Long.valueOf(qzcVar.id));
                gj7Var.n1.put(qzcVar.id, System.currentTimeMillis());
                str = qzcVar.first_name + qzcVar.last_name + n6f.p(qzcVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(rzcVar2.user);
                gj7Var.q4(arrayList2, false);
                gj7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                if (str.equals(rzcVar2.user.first_name + rzcVar2.user.last_name + n6f.p(rzcVar2.user))) {
                }
                userProfilePhoto = rzcVar2.user.photo;
                if (userProfilePhoto != null) {
                    gj7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                oqbVar = rzcVar2.bot_info;
                if (oqbVar instanceof pqb) {
                }
                yv7 notificationCenter2 = gj7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(qzcVar.id);
                objArr2[1] = rzcVar2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                yxbVar = (yxb) gj7Var.W.f(qzcVar.id);
                if (yxbVar == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                ir5 ir5Var = (ir5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                hr5 hr5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) mq1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (ir5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                x97 x97Var = new x97(r12, true, r12, hr5Var);
                                actionBarLayout.i0 = x97Var;
                                x97Var.L = true;
                                x97 x97Var2 = new x97(1, true, r12, hr5Var);
                                actionBarLayout.j0 = x97Var2;
                                x97Var2.L = true;
                            }
                            wv1 wv1Var = ir5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) hr5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) hr5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, wv1Var.k(i14, r12));
                            }
                        }
                        ArrayList<eke> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog = eVar.visibleDialog;
                        if (dialog instanceof dz0) {
                            actionBarLayout.c(((dz0) dialog).O());
                        } else if (dialog instanceof xz) {
                            actionBarLayout.c(((xz) dialog).h());
                        }
                        if (i12 == 0) {
                            if (ir5Var.h != null) {
                                wv1 wv1Var2 = ir5Var.m;
                                if (wv1Var2 != null) {
                                    actionBarLayout.f0(wv1Var2);
                                }
                                ir5Var.h.run();
                            }
                            wv1 wv1Var3 = ir5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = wv1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(aje.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = wv1Var3 != null ? wv1Var3.h(i15) : aje.v0(null, i15, true);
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
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                        actionBarLayout.s0 = 0;
                                        iArr = null;
                                    }
                                    actionBarLayout.o0 = iArr;
                                } catch (Throwable th) {
                                    actionBarLayout.o0 = null;
                                    throw th;
                                }
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof dz0) {
                            actionBarLayout.a(((dz0) dialog2).O());
                        } else if (dialog2 instanceof xz) {
                            actionBarLayout.a(((xz) dialog2).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!ir5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (ir5Var.d) {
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
                        tv1 tv1Var = ir5Var.j;
                        if (tv1Var != null) {
                            tv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = aje.a;
                    aje.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    tv1 tv1Var2 = ir5Var.i;
                    if (tv1Var2 != null) {
                        tv1Var2.run();
                    }
                    yu9 yu9Var = ir5Var.k;
                    actionBarLayout.k0 = yu9Var;
                    if (yu9Var != null) {
                        wv1 wv1Var4 = (wv1) yu9Var.b;
                        wv1Var4.B.E0.invalidate();
                        wv1Var4.o.K = 0.0f;
                        wv1Var4.p.K = 0.0f;
                        wv1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new u5(actionBarLayout, ir5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(ir5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                nv nvVar = (nv) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                crd crdVar = (crd) this.e;
                nvVar.a(0, false);
                qk.c0(i20, tL_error2, null, crdVar, Boolean.TRUE);
                return;
            case 4:
                l lVar = (l) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == lVar.b1) {
                    lVar.b0(true);
                    lVar.I = arrayList3;
                    lVar.J = str2;
                    lVar.y0[0].c.H.clear();
                    lVar.y0[0].b.n1();
                    lVar.U(0);
                    return;
                }
                return;
            case 5:
                sj6 sj6Var = (sj6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = sj6Var.f;
                if (i22 == sj6Var.s) {
                    sj6Var.w = false;
                    sj6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ni0 ni0Var = sj6Var.n;
                    if (ni0Var != null) {
                        ni0Var.b();
                    }
                    sj6Var.f();
                    return;
                }
                return;
            case 6:
                nm.h3(new jy6(this.c, this.e, (Object) xl7.b0(this.b).l0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                nm.h3(new jy6((Object) xl7.b0(this.b).l0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                hx0 hx0Var = (hx0) this.c;
                int i23 = this.b;
                cx0 cx0Var = (cx0) this.d;
                ex0 ex0Var = (ex0) this.e;
                vfa.B(hx0Var.Q).q0(tfa.b(b6f.h(hx0Var.Q).f(), hx0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    hx0.t(i23, cx0Var, ex0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 9:
                ta1 ta1Var = (ta1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                qzc qzcVar2 = (qzc) this.d;
                if (tLObject2 instanceof vid) {
                    vid vidVar = (vid) tLObject2;
                    gj7.w1(i24).q4(vidVar.users, false);
                    gj7.w1(i24).j4(vidVar.chats, false);
                    rzcVar = vidVar.full_user;
                }
                rzc rzcVar3 = rzcVar;
                yhf.m(qzcVar2, false, rzcVar3 != null && rzcVar3.video_calls_available, ta1Var.getParentActivity(), rzcVar3, j5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                yv1 yv1Var = (yv1) this.c;
                yv1Var.getNotificationCenter().k(59, Long.valueOf(yv1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(yv1Var.l5));
                yv1Var.T3 = null;
                return;
            case 12:
                yv1 yv1Var2 = (yv1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                yv1 yv1Var3 = (yv1) this.e;
                yv1Var2.getClass();
                if (zArr[0] || i25 != yv1Var2.yd || !yv1Var2.Y3 || yv1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                nm.i3(new qo1(yv1Var2, (byte) 26), 200L);
                yv1Var2.presentFragment(yv1Var3);
                if (!yv1Var2.g8() || yv1Var3.hideKeyboardOnShow() || (rs1Var = yv1Var3.e0) == null || rs1Var.getEditField() == null) {
                    return;
                }
                yv1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                yv1 yv1Var4 = (yv1) this.c;
                xl7 xl7Var = (xl7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    xl7Var.W(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    xl7Var.p(e3, true);
                }
                yv1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                e42 e42Var = (e42) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                i42 i42Var = (i42) e42Var.r;
                ov ovVar = i42Var.O;
                if (i27 == e42Var.f) {
                    if (i27 != -1) {
                        of9 adapter = ovVar.getAdapter();
                        e42 e42Var2 = i42Var.U;
                        if (adapter != e42Var2) {
                            ovVar.setAdapter(e42Var2);
                        }
                    }
                    e42Var.d = arrayList7;
                    e42Var.e = arrayList8;
                    e42Var.f();
                    return;
                }
                return;
            case 15:
                n72 n72Var = (n72) this.c;
                m72 m72Var = (m72) this.d;
                uu6 uu6Var = (uu6) this.e;
                int i28 = this.b;
                o72 o72Var = n72Var.T;
                ValueAnimator valueAnimator = o72Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                o72Var.b0 = null;
                n72Var.K = 0.0f;
                n72Var.f(m72Var, uu6Var, i28);
                n72Var.j();
                n72Var.i(o72Var.h0, false);
                return;
            case 16:
                qk.D(((g16) this.c).e, (wie) this.d, new oi(this.b, (ae2) this.e, b));
                return;
            case 17:
                hx2 hx2Var = (hx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = hx2Var.M;
                if (tL_error3 == null) {
                    u3d u3dVar = (u3d) tLObject3;
                    hx2Var.getMessagesController().q4(u3dVar.users, false);
                    hx2Var.getMessagesController().j4(u3dVar.chats, false);
                    switch (i29) {
                        case 0:
                            hx2Var.N = u3dVar.rules;
                            break;
                        case 1:
                            hx2Var.O = u3dVar.rules;
                            break;
                        case 2:
                            hx2Var.P = u3dVar.rules;
                            break;
                        case 3:
                            hx2Var.Q = u3dVar.rules;
                            break;
                        case 4:
                            hx2Var.R = u3dVar.rules;
                            break;
                        case 5:
                            hx2Var.U = u3dVar.rules;
                            break;
                        case 6:
                            hx2Var.V = u3dVar.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            hx2Var.W = u3dVar.rules;
                            break;
                        case 8:
                            hx2Var.X = u3dVar.rules;
                            break;
                        case 9:
                            hx2Var.S = u3dVar.rules;
                            break;
                        case 11:
                            hx2Var.Y = u3dVar.rules;
                            break;
                        case 12:
                            hx2Var.Z = u3dVar.rules;
                            break;
                        case 13:
                            hx2Var.a0 = u3dVar.rules;
                            break;
                        case 14:
                            hx2Var.T = u3dVar.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                hx2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                my2 my2Var = (my2) this.c;
                kf9 kf9Var = (kf9) this.d;
                int i30 = this.b;
                wie wieVar = (wie) this.e;
                if (my2Var.j != null) {
                    kf9Var.setOnItemClickListener((ye9) null);
                    kf9Var.requestDisallowInterceptTouchEvent(true);
                    my2Var.j = null;
                    my2Var.m(nm.X(kf9Var.getContext()));
                    my2Var.i = false;
                    View view = my2Var.h;
                    if (view instanceof xab) {
                        xab xabVar = (xab) view;
                        TLRPC.Document sticker = xabVar.getSticker();
                        ofa stickerPath = xabVar.getStickerPath();
                        String W = xa7.W(xabVar.getSticker(), null, Integer.valueOf(my2Var.r));
                        ky2 ky2Var = my2Var.l;
                        my2Var.j(sticker, stickerPath, W, ky2Var != null ? ky2Var.Z0(false) : null, null, i30, xabVar.H, xabVar.getParentObject(), my2Var.c0, 0);
                        xabVar.setScaled(true);
                    } else if (view instanceof uab) {
                        uab uabVar = (uab) view;
                        TLRPC.Document sticker2 = uabVar.getSticker();
                        ky2 ky2Var2 = my2Var.l;
                        my2Var.j(sticker2, null, null, ky2Var2 != null ? ky2Var2.Z0(false) : null, null, i30, false, uabVar.getParentObject(), wieVar, 0);
                        uabVar.setScaled(true);
                        my2Var.i = uabVar.h;
                    } else if (view instanceof qy2) {
                        qy2 qy2Var = (qy2) view;
                        TLRPC.Document document2 = qy2Var.getDocument();
                        ky2 ky2Var3 = my2Var.l;
                        my2Var.j(document2, null, null, ky2Var3 != null ? ky2Var3.Z0(true) : null, qy2Var.getBotInlineResult(), i30, false, qy2Var.getBotInlineResult() != null ? qy2Var.getInlineBot() : qy2Var.getParentObject(), wieVar, 0);
                        if (i30 != 1 || my2Var.m) {
                            qy2Var.setScaled(true);
                        }
                    } else if (view instanceof x14) {
                        TLRPC.Document document3 = ((x14) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            my2Var.j(document3, null, xa7.W(document3, null, Integer.valueOf(my2Var.r)), null, null, i30, false, null, wieVar, 0);
                        }
                    } else if (view instanceof d54) {
                        nn span = ((d54) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = cn.e(my2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            my2Var.j(document, null, xa7.W(document, null, Integer.valueOf(my2Var.r)), null, null, i30, false, null, wieVar, 0);
                        }
                    } else {
                        if (!(view instanceof dnb)) {
                            return;
                        }
                        Drawable drawable2 = ((dnb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof cn ? ((cn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            my2Var.j(document5, null, xa7.W(document5, null, Integer.valueOf(my2Var.r)), null, null, i30, false, null, wieVar, 0);
                        }
                    }
                    try {
                        my2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    ky2 ky2Var4 = my2Var.l;
                    if (ky2Var4 != null) {
                        ky2Var4.V();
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
                    nm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                xo3 xo3Var = (xo3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                id5 id5Var = (id5) this.e;
                ArrayList arrayList10 = xo3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - xo3Var.r0 >= 300) {
                    xo3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = xo3Var.b();
                    boolean z3 = xo3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    qe3 qe3Var = xo3Var.m0;
                    if (qe3Var != null) {
                        qe3Var.c = (int) (z4 ? 45L : 200L);
                        qe3Var.d = (int) (z4 ? 80L : 200L);
                        qe3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    xo3Var.K0 = !z3;
                    id5Var.setRightTextMargin(16);
                    String M0 = ki6.M0(xo3Var.K0 ? 2131744895 : 2131744896, null);
                    boolean z5 = xo3Var.K0;
                    ck ckVar = id5Var.b;
                    ckVar.c(M0, true, z5);
                    ckVar.setVisibility(0);
                    xo3Var.s0 = null;
                    View view2 = (View) id5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!xo3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    xo3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (xo3Var.K0) {
                        xo3Var.q(i37, max);
                        if (z4) {
                            nm.i3(new k23(xo3Var, i36, b2), 350L);
                        } else {
                            xo3Var.g(i36);
                        }
                    } else {
                        xo3Var.g(i36);
                        xo3Var.p(i37, max);
                    }
                    zg3 zg3Var = xo3Var.t0;
                    if (zg3Var != null) {
                        nm.r(zg3Var);
                    }
                    if (!z4) {
                        xo3Var.q0 = false;
                        return;
                    }
                    xo3Var.q0 = true;
                    zg3 zg3Var2 = new zg3(xo3Var, view2, (byte) 10);
                    xo3Var.t0 = zg3Var2;
                    nm.i3(zg3Var2, 400L);
                    return;
                }
                return;
            case 21:
                i5a i5aVar = (i5a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = i5aVar.w0;
                if (i38 == i5aVar.h0 && (tLObject4 instanceof pcd)) {
                    pcd pcdVar = (pcd) tLObject4;
                    i5aVar.w = pcdVar instanceof rcd ? ((rcd) pcdVar).messages.size() : pcdVar instanceof tcd ? ((tcd) pcdVar).count : 0;
                    i5aVar.x = pcdVar.next_rate;
                    i5aVar.H = str4;
                    gj7.w1(i39).q4(pcdVar.users, false);
                    gj7.w1(i39).j4(pcdVar.chats, false);
                    for (int i40 = 0; i40 < pcdVar.messages.size(); i40++) {
                        i5aVar.y.add(new xa7(i39, pcdVar.messages.get(i40), false, true));
                    }
                    dl3 dl3Var = i5aVar.Y;
                    if (dl3Var != null) {
                        dl3Var.e(i5aVar.H0 > 0, true);
                    }
                    i5aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (xq3) this.d, (String) this.e, (byte[]) this.c);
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
                tub tubVar = (tub) this.d;
                zm3 zm3Var = (zm3) this.e;
                String str5 = LaunchActivity.I1;
                yv7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", tubVar.id);
                if (gj7.w1(launchActivity.S).C(bundle, zm3Var, null, null)) {
                    launchActivity.v0(new yv1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ qv6(jf9 jf9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = jf9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ qv6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qv6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qv6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ qv6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
