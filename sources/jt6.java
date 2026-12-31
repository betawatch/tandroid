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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jt6(int i, ArrayList arrayList, HashMap hashMap, yjf yjfVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = yjfVar;
    }

    private final void a() {
        yc4 yc4Var = (yc4) this.c;
        pc4 pc4Var = (pc4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = yc4Var.k;
        int i2 = this.b;
        if (i2 == i && yc4Var.f && pc4Var != null) {
            pc4Var.run();
        }
        yc4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        vp4 vp4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        yjf yjfVar = (yjf) this.d;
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
                    arrayList.add(Long.valueOf(nth.n((bnc) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            vp4Var = new vp4(eVar, i, arrayList);
        } else {
            vp4Var = new vp4(eVar, i, null);
        }
        vp4Var.v2 = yjfVar;
        eVar.showDialog(vp4Var);
    }

    private final void c() {
        v85 v85Var = (v85) this.c;
        x7g x7gVar = (x7g) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (v85Var.c(x7gVar, i)) {
            v85Var.f(str);
            return;
        }
        v85Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        u85 u85Var = (u85) this.c;
        x7g x7gVar = (x7g) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        v85 v85Var = u85Var.c;
        if (v85Var.c(x7gVar, this.b)) {
            c cVar = v85Var.c;
            String str = v85Var.b;
            bt3 bt3Var = v85Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                qp8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                v85Var.d(sb.toString());
                v85Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                v85Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(v85Var.f, jSONObject.optString("id"))) {
                    v85Var.e = true;
                    v85Var.j = 0;
                    v85Var.l = SystemClock.elapsedRealtime();
                    pm.r(v85Var.o);
                    pm.r(bt3Var);
                    pm.i3(bt3Var, 15000L);
                    v85Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                v85Var.d("received pong");
                v85Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!v85Var.e) {
                v85Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    v85Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = qp8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                v85Var.d(p.toString());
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
                        v85Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long G1;
        fh5 fh5Var = (fh5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        fh5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            pm.h3(new t85(fh5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = rf6.D0().S0(lowerCase, true, false);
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
            if (tLObject instanceof ksb) {
                G1 = ((ksb) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = z77.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            s8d b2 = gg7.w1(fh5Var.x.a).b2(Long.valueOf(G1));
            if (!iif.D(b2)) {
                String lowerCase2 = iif.r(b2).toLowerCase();
                String S02 = rf6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || dd8.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dd8.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = iif.p(b2);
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
        pm.h3(new t85(fh5Var, i, arrayList2, b));
    }

    private final void f() {
        c1a c1aVar = (c1a) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = c1aVar.T;
        ArrayList arrayList = c1aVar.U;
        if (this.b == c1aVar.Z) {
            boolean isEmpty = arrayList.isEmpty();
            c1aVar.Y = false;
            if (tLObject instanceof pnd) {
                pnd pndVar = (pnd) tLObject;
                if (pndVar instanceof rnd) {
                    c1aVar.c0 = ((rnd) pndVar).messages.size();
                } else if (pndVar instanceof tnd) {
                    c1aVar.c0 = ((tnd) pndVar).count;
                }
                c1aVar.f0 = pndVar.next_rate;
                gg7.w1(i).o4(pndVar.users, false);
                gg7.w1(i).h4(pndVar.chats, false);
                for (int i2 = 0; i2 < pndVar.messages.size(); i2++) {
                    z77 z77Var = new z77(i, pndVar.messages.get(i2), false, true);
                    z77Var.a6(str, true);
                    arrayList.add(z77Var);
                }
                c1aVar.b0 = arrayList.size() >= c1aVar.c0;
                c1aVar.X();
            } else {
                c1aVar.b0 = true;
                c1aVar.c0 = arrayList.size();
            }
            c1aVar.O(true);
            if (isEmpty) {
                c1aVar.i0.z0.g1(0, 0);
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
        q9d q9dVar;
        qlb qlbVar;
        int i2;
        int i3;
        qub qubVar;
        e eVar;
        int[] iArr;
        xr1 xr1Var;
        TLRPC.Document document;
        byte b = 5;
        int i4 = 2;
        t8d t8dVar = null;
        r10 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                cw6 cw6Var = (cw6) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (jxbVar == null) {
                    bld bldVar = (bld) tLObject;
                    cw6Var.f0[i5] = bldVar.count;
                    gg7.w1(cw6Var.currentAccount).c4.edit().putInt(loa.k(i5, "archivedStickersCount"), bldVar.count).commit();
                    cw6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                gg7 gg7Var = (gg7) this.c;
                t8d t8dVar2 = (t8d) this.d;
                s8d s8dVar = (s8d) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                gg7Var.K4(t8dVar2.user.id, t8dVar2.settings);
                long j = s8dVar.id;
                knc kncVar = t8dVar2.notify_settings;
                jv7 jv7Var = gg7Var.getNotificationsController().k0;
                jv7Var.getClass();
                if (kncVar != null) {
                    Utilities.e.b(new k50((Object) jv7Var, j, 0L, (Object) kncVar, (byte) 12));
                }
                qlb qlbVar2 = t8dVar2.bot_info;
                if (qlbVar2 instanceof rlb) {
                    qlbVar2.user_id = s8dVar.id;
                    gg7Var.getMediaDataController().I1(s8dVar.id, t8dVar2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(s8dVar.id);
                if (t8dVar2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(s8dVar.id, 1);
                        gg7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    gg7Var.getNotificationCenter().k(46, new Object[0]);
                }
                gg7Var.g1.k(s8dVar.id, t8dVar2);
                long j2 = s8dVar.id;
                bm6 bm6Var = gg7Var.b5;
                nrc nrcVar = (nrc) bm6Var.f(j2);
                if (nrcVar != null) {
                    nrc q = iif.q(t8dVar2);
                    if (!iif.d(nrcVar, q)) {
                        if (q == null) {
                            bm6Var.l(j2);
                        } else {
                            bm6Var.k(j2, q);
                        }
                        z = true;
                        gg7Var.o4.X(s8dVar.id);
                        l0b.v(gg7Var.currentAccount, false).N(t8dVar2);
                        gg7Var.m1.remove(Long.valueOf(s8dVar.id));
                        gg7Var.n1.put(s8dVar.id, System.currentTimeMillis());
                        str = s8dVar.first_name + s8dVar.last_name + iif.p(s8dVar);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(t8dVar2.user);
                        gg7Var.o4(arrayList, false);
                        gg7Var.getMessagesStorage().s1(arrayList, null, false, true);
                        if (str.equals(t8dVar2.user.first_name + t8dVar2.user.last_name + iif.p(t8dVar2.user))) {
                            i = 2;
                            gg7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        q9dVar = t8dVar2.user.photo;
                        if (q9dVar != null && q9dVar.has_video) {
                            gg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        qlbVar = t8dVar2.bot_info;
                        if (qlbVar instanceof rlb) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            qlbVar.user_id = t8dVar2.id;
                            i3 = 0;
                            i2 = 2;
                            gg7Var.getNotificationCenter().k(69, t8dVar2.bot_info, Integer.valueOf(i6), Long.valueOf(s8dVar.id));
                        }
                        ws7 notificationCenter = gg7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(s8dVar.id);
                        objArr[1] = t8dVar2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            gg7Var.getNotificationCenter().k(ws7.o3, new Object[i3]);
                        }
                        qubVar = (qub) gg7Var.W.f(s8dVar.id);
                        if (qubVar == null) {
                            if ((t8dVar2.flags & 2048) != 0) {
                                int i7 = qubVar.folder_id;
                                int i8 = t8dVar2.folder_id;
                                if (i7 != i8) {
                                    qubVar.folder_id = i8;
                                    gg7Var.m5(null);
                                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((t8dVar2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = qubVar.ttl_period;
                                int i10 = t8dVar2.ttl_period;
                                if (i9 != i10) {
                                    qubVar.ttl_period = i10;
                                    gg7Var.getNotificationCenter().k(3, new Object[0]);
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
                gg7Var.o4.X(s8dVar.id);
                l0b.v(gg7Var.currentAccount, false).N(t8dVar2);
                gg7Var.m1.remove(Long.valueOf(s8dVar.id));
                gg7Var.n1.put(s8dVar.id, System.currentTimeMillis());
                str = s8dVar.first_name + s8dVar.last_name + iif.p(s8dVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(t8dVar2.user);
                gg7Var.o4(arrayList2, false);
                gg7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                if (str.equals(t8dVar2.user.first_name + t8dVar2.user.last_name + iif.p(t8dVar2.user))) {
                }
                q9dVar = t8dVar2.user.photo;
                if (q9dVar != null) {
                    gg7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                qlbVar = t8dVar2.bot_info;
                if (qlbVar instanceof rlb) {
                }
                ws7 notificationCenter2 = gg7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(s8dVar.id);
                objArr2[1] = t8dVar2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                qubVar = (qub) gg7Var.W.f(s8dVar.id);
                if (qubVar == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                eo5 eo5Var = (eo5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                do5 do5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) vp1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (eo5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                c77 c77Var = new c77(r12, true, r12, do5Var);
                                actionBarLayout.i0 = c77Var;
                                c77Var.L = true;
                                c77 c77Var2 = new c77(1, true, r12, do5Var);
                                actionBarLayout.j0 = c77Var2;
                                c77Var2.L = true;
                            }
                            uu1 uu1Var = eo5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) do5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) do5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, uu1Var.k(i14, r12));
                            }
                        }
                        ArrayList<dwe> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog = eVar.visibleDialog;
                        if (dialog instanceof sy0) {
                            actionBarLayout.c(((sy0) dialog).N());
                        } else if (dialog instanceof tz) {
                            actionBarLayout.c(((tz) dialog).h());
                        }
                        if (i12 == 0) {
                            if (eo5Var.h != null) {
                                uu1 uu1Var2 = eo5Var.m;
                                if (uu1Var2 != null) {
                                    actionBarLayout.f0(uu1Var2);
                                }
                                eo5Var.h.run();
                            }
                            uu1 uu1Var3 = eo5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = uu1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(ave.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = uu1Var3 != null ? uu1Var3.h(i15) : ave.v0(null, i15, true);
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
                                        qe4.g(e, true);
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
                        if (dialog2 instanceof sy0) {
                            actionBarLayout.a(((sy0) dialog2).N());
                        } else if (dialog2 instanceof tz) {
                            actionBarLayout.a(((tz) dialog2).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!eo5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (eo5Var.d) {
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
                        ru1 ru1Var = eo5Var.j;
                        if (ru1Var != null) {
                            ru1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = ave.a;
                    ave.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    ru1 ru1Var2 = eo5Var.i;
                    if (ru1Var2 != null) {
                        ru1Var2.run();
                    }
                    dig digVar = eo5Var.k;
                    actionBarLayout.k0 = digVar;
                    if (digVar != null) {
                        uu1 uu1Var4 = (uu1) digVar.a;
                        uu1Var4.B.E0.invalidate();
                        uu1Var4.o.K = 0.0f;
                        uu1Var4.p.K = 0.0f;
                        uu1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new w5(actionBarLayout, eo5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(eo5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ov ovVar = (ov) this.c;
                int i20 = this.b;
                jxb jxbVar2 = (jxb) this.d;
                z2e z2eVar = (z2e) this.e;
                ovVar.a(0, false);
                sk.c0(i20, jxbVar2, null, z2eVar, Boolean.TRUE);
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
                u42 u42Var = (u42) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = u42Var.f;
                if (i22 == u42Var.s) {
                    u42Var.w = false;
                    u42Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    hi0 hi0Var = u42Var.n;
                    if (hi0Var != null) {
                        hi0Var.b();
                    }
                    u42Var.f();
                    return;
                }
                return;
            case 6:
                pm.h3(new ft6(this.c, this.e, (Object) wi7.c0(this.b).m0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                pm.h3(new ft6((Object) wi7.c0(this.b).m0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                ww0 ww0Var = (ww0) this.c;
                int i23 = this.b;
                sw0 sw0Var = (sw0) this.d;
                uw0 uw0Var = (uw0) this.e;
                hba.B(ww0Var.Q).q0(fba.c(zhf.h(ww0Var.Q).f(), ww0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    ww0.t(i23, sw0Var, uw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 9:
                fa1 fa1Var = (fa1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                s8d s8dVar2 = (s8d) this.d;
                if (tLObject2 instanceof kud) {
                    kud kudVar = (kud) tLObject2;
                    gg7.w1(i24).o4(kudVar.users, false);
                    gg7.w1(i24).h4(kudVar.chats, false);
                    t8dVar = kudVar.full_user;
                }
                t8d t8dVar3 = t8dVar;
                pei.m(s8dVar2, false, t8dVar3 != null && t8dVar3.video_calls_available, fa1Var.getParentActivity(), t8dVar3, l5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                wu1 wu1Var = (wu1) this.c;
                wu1Var.getNotificationCenter().k(59, Long.valueOf(wu1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(wu1Var.l5));
                wu1Var.T3 = null;
                return;
            case 12:
                wu1 wu1Var2 = (wu1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                wu1 wu1Var3 = (wu1) this.e;
                wu1Var2.getClass();
                if (zArr[0] || i25 != wu1Var2.yd || !wu1Var2.Y3 || wu1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                pm.i3(new zn1(wu1Var2, (byte) 26), 200L);
                wu1Var2.presentFragment(wu1Var3);
                if (!wu1Var2.g8() || wu1Var3.hideKeyboardOnShow() || (xr1Var = wu1Var3.e0) == null || xr1Var.getEditField() == null) {
                    return;
                }
                wu1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                wu1 wu1Var4 = (wu1) this.c;
                wi7 wi7Var = (wi7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    wi7Var.X(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    wi7Var.p(e3, true);
                }
                wu1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                b32 b32Var = (b32) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                f32 f32Var = (f32) b32Var.r;
                pv pvVar = f32Var.O;
                if (i27 == b32Var.f) {
                    if (i27 != -1) {
                        vb9 adapter = pvVar.getAdapter();
                        b32 b32Var2 = f32Var.U;
                        if (adapter != b32Var2) {
                            pvVar.setAdapter(b32Var2);
                        }
                    }
                    b32Var.d = arrayList7;
                    b32Var.e = arrayList8;
                    b32Var.f();
                    return;
                }
                return;
            case 15:
                j62 j62Var = (j62) this.c;
                i62 i62Var = (i62) this.d;
                ds6 ds6Var = (ds6) this.e;
                int i28 = this.b;
                k62 k62Var = j62Var.T;
                ValueAnimator valueAnimator = k62Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                k62Var.b0 = null;
                j62Var.K = 0.0f;
                j62Var.f(i62Var, ds6Var, i28);
                j62Var.j();
                j62Var.i(k62Var.h0, false);
                return;
            case 16:
                sk.D(((wx5) this.c).e, (wue) this.d, new qi(this.b, (rc2) this.e, b));
                return;
            case 17:
                uv2 uv2Var = (uv2) this.c;
                jxb jxbVar3 = (jxb) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = uv2Var.M;
                if (jxbVar3 == null) {
                    qed qedVar = (qed) tLObject3;
                    uv2Var.getMessagesController().o4(qedVar.users, false);
                    uv2Var.getMessagesController().h4(qedVar.chats, false);
                    switch (i29) {
                        case 0:
                            uv2Var.N = qedVar.rules;
                            break;
                        case 1:
                            uv2Var.O = qedVar.rules;
                            break;
                        case 2:
                            uv2Var.P = qedVar.rules;
                            break;
                        case 3:
                            uv2Var.Q = qedVar.rules;
                            break;
                        case 4:
                            uv2Var.R = qedVar.rules;
                            break;
                        case 5:
                            uv2Var.U = qedVar.rules;
                            break;
                        case 6:
                            uv2Var.V = qedVar.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            uv2Var.W = qedVar.rules;
                            break;
                        case 8:
                            uv2Var.X = qedVar.rules;
                            break;
                        case 9:
                            uv2Var.S = qedVar.rules;
                            break;
                        case 11:
                            uv2Var.Y = qedVar.rules;
                            break;
                        case 12:
                            uv2Var.Z = qedVar.rules;
                            break;
                        case 13:
                            uv2Var.a0 = qedVar.rules;
                            break;
                        case 14:
                            uv2Var.T = qedVar.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                uv2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                zw2 zw2Var = (zw2) this.c;
                rb9 rb9Var = (rb9) this.d;
                int i30 = this.b;
                wue wueVar = (wue) this.e;
                if (zw2Var.j != null) {
                    rb9Var.setOnItemClickListener((fb9) null);
                    rb9Var.requestDisallowInterceptTouchEvent(true);
                    zw2Var.j = null;
                    zw2Var.m(pm.X(rb9Var.getContext()));
                    zw2Var.i = false;
                    View view = zw2Var.h;
                    if (view instanceof p5b) {
                        p5b p5bVar = (p5b) view;
                        TLRPC.Document sticker = p5bVar.getSticker();
                        bba stickerPath = p5bVar.getStickerPath();
                        String W = z77.W(p5bVar.getSticker(), null, Integer.valueOf(zw2Var.r));
                        xw2 xw2Var = zw2Var.l;
                        zw2Var.j(sticker, stickerPath, W, xw2Var != null ? xw2Var.V0(false) : null, null, i30, p5bVar.H, p5bVar.getParentObject(), zw2Var.c0, 0);
                        p5bVar.setScaled(true);
                    } else if (view instanceof m5b) {
                        m5b m5bVar = (m5b) view;
                        TLRPC.Document sticker2 = m5bVar.getSticker();
                        xw2 xw2Var2 = zw2Var.l;
                        zw2Var.j(sticker2, null, null, xw2Var2 != null ? xw2Var2.V0(false) : null, null, i30, false, m5bVar.getParentObject(), wueVar, 0);
                        m5bVar.setScaled(true);
                        zw2Var.i = m5bVar.h;
                    } else if (view instanceof dx2) {
                        dx2 dx2Var = (dx2) view;
                        TLRPC.Document document2 = dx2Var.getDocument();
                        xw2 xw2Var3 = zw2Var.l;
                        zw2Var.j(document2, null, null, xw2Var3 != null ? xw2Var3.V0(true) : null, dx2Var.getBotInlineResult(), i30, false, dx2Var.getBotInlineResult() != null ? dx2Var.getInlineBot() : dx2Var.getParentObject(), wueVar, 0);
                        if (i30 != 1 || zw2Var.m) {
                            dx2Var.setScaled(true);
                        }
                    } else if (view instanceof f04) {
                        TLRPC.Document document3 = ((f04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            zw2Var.j(document3, null, z77.W(document3, null, Integer.valueOf(zw2Var.r)), null, null, i30, false, null, wueVar, 0);
                        }
                    } else if (view instanceof h34) {
                        pn span = ((h34) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = en.e(zw2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            zw2Var.j(document, null, z77.W(document, null, Integer.valueOf(zw2Var.r)), null, null, i30, false, null, wueVar, 0);
                        }
                    } else {
                        if (!(view instanceof aib)) {
                            return;
                        }
                        Drawable drawable2 = ((aib) view).b;
                        TLRPC.Document document5 = drawable2 instanceof en ? ((en) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            zw2Var.j(document5, null, z77.W(document5, null, Integer.valueOf(zw2Var.r)), null, null, i30, false, null, wueVar, 0);
                        }
                    }
                    try {
                        zw2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    xw2 xw2Var4 = zw2Var.l;
                    if (xw2Var4 != null) {
                        xw2Var4.T();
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
                    pm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                in3 in3Var = (in3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                qa5 qa5Var = (qa5) this.e;
                ArrayList arrayList10 = in3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - in3Var.r0 >= 300) {
                    in3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = in3Var.b();
                    boolean z3 = in3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    ad3 ad3Var = in3Var.m0;
                    if (ad3Var != null) {
                        ad3Var.c = (int) (z4 ? 45L : 200L);
                        ad3Var.d = (int) (z4 ? 80L : 200L);
                        ad3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    in3Var.K0 = !z3;
                    qa5Var.setRightTextMargin(16);
                    String M0 = rf6.M0(in3Var.K0 ? 2131744862 : 2131744863, null);
                    boolean z5 = in3Var.K0;
                    ek ekVar = qa5Var.b;
                    ekVar.c(M0, true, z5);
                    ekVar.setVisibility(0);
                    in3Var.s0 = null;
                    View view2 = (View) qa5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!in3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    in3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (in3Var.K0) {
                        in3Var.q(i37, max);
                        if (z4) {
                            pm.i3(new w03(in3Var, i36, b2), 350L);
                        } else {
                            in3Var.g(i36);
                        }
                    } else {
                        in3Var.g(i36);
                        in3Var.p(i37, max);
                    }
                    jf3 jf3Var = in3Var.t0;
                    if (jf3Var != null) {
                        pm.r(jf3Var);
                    }
                    if (!z4) {
                        in3Var.q0 = false;
                        return;
                    }
                    in3Var.q0 = true;
                    jf3 jf3Var2 = new jf3(in3Var, view2, (byte) 10);
                    in3Var.t0 = jf3Var2;
                    pm.i3(jf3Var2, 400L);
                    return;
                }
                return;
            case 21:
                in3 in3Var2 = (in3) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = in3Var2.w0;
                if (i38 == in3Var2.h0 && (tLObject4 instanceof pnd)) {
                    pnd pndVar = (pnd) tLObject4;
                    in3Var2.w = pndVar instanceof rnd ? ((rnd) pndVar).messages.size() : pndVar instanceof tnd ? ((tnd) pndVar).count : 0;
                    in3Var2.x = pndVar.next_rate;
                    in3Var2.H = str4;
                    gg7.w1(i39).o4(pndVar.users, false);
                    gg7.w1(i39).h4(pndVar.chats, false);
                    for (int i40 = 0; i40 < pndVar.messages.size(); i40++) {
                        in3Var2.y.add(new z77(i39, pndVar.messages.get(i40), false, true));
                    }
                    nj3 nj3Var = in3Var2.Y;
                    if (nj3Var != null) {
                        nj3Var.d(in3Var2.H0 > 0, true);
                    }
                    in3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (ip3) this.d, (String) this.e, (byte[]) this.c);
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
                iqb iqbVar = (iqb) this.d;
                jl3 jl3Var = (jl3) this.e;
                String str5 = LaunchActivity.I1;
                ws7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", iqbVar.id);
                if (gg7.w1(launchActivity.S).C(bundle, jl3Var, null, null)) {
                    launchActivity.v0(new wu1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ jt6(qb9 qb9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = qb9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ jt6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ jt6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ jt6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ jt6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
