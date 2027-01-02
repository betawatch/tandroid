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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class er6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ er6(int i, ArrayList arrayList, HashMap hashMap, xjf xjfVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = xjfVar;
    }

    private final void a() {
        fb4 fb4Var = (fb4) this.c;
        wa4 wa4Var = (wa4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = fb4Var.k;
        int i2 = this.b;
        if (i2 == i && fb4Var.f && wa4Var != null) {
            wa4Var.run();
        }
        fb4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        bo4 bo4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        xjf xjfVar = (xjf) this.d;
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
                    arrayList.add(Long.valueOf(pth.n((ylc) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            bo4Var = new bo4(eVar, i, arrayList);
        } else {
            bo4Var = new bo4(eVar, i, null);
        }
        bo4Var.v2 = xjfVar;
        eVar.showDialog(bo4Var);
    }

    private final void c() {
        z65 z65Var = (z65) this.c;
        r7g r7gVar = (r7g) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (z65Var.c(r7gVar, i)) {
            z65Var.f(str);
            return;
        }
        z65Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        y65 y65Var = (y65) this.c;
        r7g r7gVar = (r7g) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        z65 z65Var = y65Var.c;
        if (z65Var.c(r7gVar, this.b)) {
            c cVar = z65Var.c;
            String str = z65Var.b;
            zq3 zq3Var = z65Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                qm8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                z65Var.d(sb.toString());
                z65Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                z65Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(z65Var.f, jSONObject.optString("id"))) {
                    z65Var.e = true;
                    z65Var.j = 0;
                    z65Var.l = SystemClock.elapsedRealtime();
                    pm.r(z65Var.o);
                    pm.r(zq3Var);
                    pm.i3(zq3Var, 15000L);
                    z65Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                z65Var.d("received pong");
                z65Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!z65Var.e) {
                z65Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    z65Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = qm8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                z65Var.d(p.toString());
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
                        z65Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long G1;
        jf5 jf5Var = (jf5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        jf5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            pm.h3(new x65(jf5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = md6.D0().S0(lowerCase, true, false);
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
            if (tLObject instanceof qnb) {
                G1 = ((qnb) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = n57.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            w8d b2 = rd7.w1(jf5Var.x.a).b2(Long.valueOf(G1));
            if (!hif.D(b2)) {
                String lowerCase2 = hif.r(b2).toLowerCase();
                String S02 = md6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || sr2.A(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || sr2.A(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = hif.p(b2);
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
        pm.h3(new x65(jf5Var, i, arrayList2, b));
    }

    private final void f() {
        sw9 sw9Var = (sw9) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = sw9Var.T;
        ArrayList arrayList = sw9Var.U;
        if (this.b == sw9Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            sw9Var.Y = false;
            if (tLObject instanceof und) {
                und undVar = (und) tLObject;
                if (undVar instanceof wnd) {
                    sw9Var.c0 = ((wnd) undVar).messages.size();
                } else if (undVar instanceof ynd) {
                    sw9Var.c0 = ((ynd) undVar).count;
                }
                sw9Var.f0 = undVar.next_rate;
                rd7.w1(i).o4(undVar.users, false);
                rd7.w1(i).h4(undVar.chats, false);
                for (int i2 = 0; i2 < undVar.messages.size(); i2++) {
                    n57 n57Var = new n57(i, undVar.messages.get(i2), false, true);
                    n57Var.a6(str, true);
                    arrayList.add(n57Var);
                }
                sw9Var.b0 = arrayList.size() >= sw9Var.c0;
                sw9Var.X();
            } else {
                sw9Var.b0 = true;
                sw9Var.c0 = arrayList.size();
            }
            sw9Var.O(true);
            if (isEmpty) {
                sw9Var.i0.z0.g1(0, 0);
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
        u9d u9dVar;
        igb igbVar;
        int i2;
        int i3;
        krb krbVar;
        e eVar;
        int[] iArr;
        pr1 pr1Var;
        dsb dsbVar;
        byte b = 5;
        int i4 = 2;
        x8d x8dVar = null;
        r10 = null;
        eub eubVar = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                ut6 ut6Var = (ut6) this.c;
                bvb bvbVar = (bvb) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (bvbVar == null) {
                    fld fldVar = (fld) tLObject;
                    ut6Var.f0[i5] = fldVar.count;
                    rd7.w1(ut6Var.currentAccount).c4.edit().putInt(dja.j(i5, "archivedStickersCount"), fldVar.count).commit();
                    ut6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                rd7 rd7Var = (rd7) this.c;
                x8d x8dVar2 = (x8d) this.d;
                w8d w8dVar = (w8d) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = rd7Var.C0;
                rd7Var.K4(x8dVar2.user.id, x8dVar2.settings);
                long j = w8dVar.id;
                hmc hmcVar = x8dVar2.notify_settings;
                c50 c50Var = rd7Var.getNotificationsController().k0;
                c50Var.getClass();
                if (hmcVar != null) {
                    Utilities.e.b(new j50((Object) c50Var, j, 0L, (Object) hmcVar, (byte) 12));
                }
                igb igbVar2 = x8dVar2.bot_info;
                if (igbVar2 instanceof jgb) {
                    igbVar2.user_id = w8dVar.id;
                    rd7Var.getMediaDataController().I1(w8dVar.id, x8dVar2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(w8dVar.id);
                if (x8dVar2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(w8dVar.id, 1);
                        rd7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    rd7Var.getNotificationCenter().k(46, new Object[0]);
                }
                rd7Var.g1.k(w8dVar.id, x8dVar2);
                long j2 = w8dVar.id;
                xj6 xj6Var = rd7Var.b5;
                jrc jrcVar = (jrc) xj6Var.f(j2);
                if (jrcVar != null) {
                    jrc q = hif.q(x8dVar2);
                    if (!hif.d(jrcVar, q)) {
                        if (q == null) {
                            xj6Var.l(j2);
                        } else {
                            xj6Var.k(j2, q);
                        }
                        z = true;
                        rd7Var.o4.X(w8dVar.id);
                        nva.v(rd7Var.currentAccount, false).N(x8dVar2);
                        rd7Var.m1.remove(Long.valueOf(w8dVar.id));
                        rd7Var.n1.put(w8dVar.id, System.currentTimeMillis());
                        str = w8dVar.first_name + w8dVar.last_name + hif.p(w8dVar);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(x8dVar2.user);
                        rd7Var.o4(arrayList, false);
                        rd7Var.getMessagesStorage().s1(arrayList, null, false, true);
                        if (str.equals(x8dVar2.user.first_name + x8dVar2.user.last_name + hif.p(x8dVar2.user))) {
                            i = 2;
                            rd7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        u9dVar = x8dVar2.user.photo;
                        if (u9dVar != null && u9dVar.has_video) {
                            rd7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        igbVar = x8dVar2.bot_info;
                        if (igbVar instanceof jgb) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            igbVar.user_id = x8dVar2.id;
                            i3 = 0;
                            i2 = 2;
                            rd7Var.getNotificationCenter().k(69, x8dVar2.bot_info, Integer.valueOf(i6), Long.valueOf(w8dVar.id));
                        }
                        jq7 notificationCenter = rd7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(w8dVar.id);
                        objArr[1] = x8dVar2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            rd7Var.getNotificationCenter().k(jq7.o3, new Object[i3]);
                        }
                        krbVar = (krb) rd7Var.W.f(w8dVar.id);
                        if (krbVar == null) {
                            if ((x8dVar2.flags & 2048) != 0) {
                                int i7 = krbVar.folder_id;
                                int i8 = x8dVar2.folder_id;
                                if (i7 != i8) {
                                    krbVar.folder_id = i8;
                                    rd7Var.m5(null);
                                    rd7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((x8dVar2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = krbVar.ttl_period;
                                int i10 = x8dVar2.ttl_period;
                                if (i9 != i10) {
                                    krbVar.ttl_period = i10;
                                    rd7Var.getNotificationCenter().k(3, new Object[0]);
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
                rd7Var.o4.X(w8dVar.id);
                nva.v(rd7Var.currentAccount, false).N(x8dVar2);
                rd7Var.m1.remove(Long.valueOf(w8dVar.id));
                rd7Var.n1.put(w8dVar.id, System.currentTimeMillis());
                str = w8dVar.first_name + w8dVar.last_name + hif.p(w8dVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(x8dVar2.user);
                rd7Var.o4(arrayList2, false);
                rd7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                if (str.equals(x8dVar2.user.first_name + x8dVar2.user.last_name + hif.p(x8dVar2.user))) {
                }
                u9dVar = x8dVar2.user.photo;
                if (u9dVar != null) {
                    rd7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                igbVar = x8dVar2.bot_info;
                if (igbVar instanceof jgb) {
                }
                jq7 notificationCenter2 = rd7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(w8dVar.id);
                objArr2[1] = x8dVar2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                krbVar = (krb) rd7Var.W.f(w8dVar.id);
                if (krbVar == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                gm5 gm5Var = (gm5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                fm5 fm5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) op1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (gm5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                q47 q47Var = new q47(r12, true, r12, fm5Var);
                                actionBarLayout.i0 = q47Var;
                                q47Var.L = true;
                                q47 q47Var2 = new q47(1, true, r12, fm5Var);
                                actionBarLayout.j0 = q47Var2;
                                q47Var2.L = true;
                            }
                            iu1 iu1Var = gm5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) fm5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) fm5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, iu1Var.k(i14, r12));
                            }
                        }
                        ArrayList<hwe> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog = eVar.visibleDialog;
                        if (dialog instanceof ny0) {
                            actionBarLayout.c(((ny0) dialog).O());
                        } else if (dialog instanceof sz) {
                            actionBarLayout.c(((sz) dialog).h());
                        }
                        if (i12 == 0) {
                            if (gm5Var.h != null) {
                                iu1 iu1Var2 = gm5Var.m;
                                if (iu1Var2 != null) {
                                    actionBarLayout.f0(iu1Var2);
                                }
                                gm5Var.h.run();
                            }
                            iu1 iu1Var3 = gm5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = iu1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(eve.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = iu1Var3 != null ? iu1Var3.h(i15) : eve.v0(null, i15, true);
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
                                        xc4.g(e, true);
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
                        if (dialog2 instanceof ny0) {
                            actionBarLayout.a(((ny0) dialog2).O());
                        } else if (dialog2 instanceof sz) {
                            actionBarLayout.a(((sz) dialog2).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!gm5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (gm5Var.d) {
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
                        fu1 fu1Var = gm5Var.j;
                        if (fu1Var != null) {
                            fu1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = eve.a;
                    eve.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    fu1 fu1Var2 = gm5Var.i;
                    if (fu1Var2 != null) {
                        fu1Var2.run();
                    }
                    pk6 pk6Var = gm5Var.k;
                    actionBarLayout.k0 = pk6Var;
                    if (pk6Var != null) {
                        iu1 iu1Var4 = (iu1) pk6Var.b;
                        iu1Var4.B.E0.invalidate();
                        iu1Var4.o.K = 0.0f;
                        iu1Var4.p.K = 0.0f;
                        iu1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new w5(actionBarLayout, gm5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(gm5Var.l);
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
                bvb bvbVar2 = (bvb) this.d;
                e3e e3eVar = (e3e) this.e;
                ovVar.a(0, false);
                sk.c0(i20, bvbVar2, null, e3eVar, Boolean.TRUE);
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
                h42 h42Var = (h42) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = h42Var.f;
                if (i22 == h42Var.s) {
                    h42Var.w = false;
                    h42Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    gi0 gi0Var = h42Var.n;
                    if (gi0Var != null) {
                        gi0Var.b();
                    }
                    h42Var.f();
                    return;
                }
                return;
            case 6:
                pm.h3(new ar6(this.c, this.e, (Object) hg7.c0(this.b).m0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                pm.h3(new ar6((Object) hg7.c0(this.b).m0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                sw0 sw0Var = (sw0) this.c;
                int i23 = this.b;
                ow0 ow0Var = (ow0) this.d;
                qw0 qw0Var = (qw0) this.e;
                u6a.B(sw0Var.Q).q0(s6a.e(yhf.h(sw0Var.Q).f(), sw0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    sw0.t(i23, ow0Var, qw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 9:
                z91 z91Var = (z91) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                w8d w8dVar2 = (w8d) this.d;
                if (tLObject2 instanceof pud) {
                    pud pudVar = (pud) tLObject2;
                    rd7.w1(i24).o4(pudVar.users, false);
                    rd7.w1(i24).h4(pudVar.chats, false);
                    x8dVar = pudVar.full_user;
                }
                x8d x8dVar3 = x8dVar;
                efi.m(w8dVar2, false, x8dVar3 != null && x8dVar3.video_calls_available, z91Var.getParentActivity(), x8dVar3, l5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                ku1 ku1Var = (ku1) this.c;
                ku1Var.getNotificationCenter().k(59, Long.valueOf(ku1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(ku1Var.l5));
                ku1Var.T3 = null;
                return;
            case 12:
                ku1 ku1Var2 = (ku1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                ku1 ku1Var3 = (ku1) this.e;
                ku1Var2.getClass();
                if (zArr[0] || i25 != ku1Var2.yd || !ku1Var2.Y3 || ku1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                pm.i3(new sn1(ku1Var2, (byte) 26), 200L);
                ku1Var2.presentFragment(ku1Var3);
                if (!ku1Var2.g8() || ku1Var3.hideKeyboardOnShow() || (pr1Var = ku1Var3.e0) == null || pr1Var.getEditField() == null) {
                    return;
                }
                ku1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                ku1 ku1Var4 = (ku1) this.c;
                hg7 hg7Var = (hg7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    hg7Var.X(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        eubVar = (eub) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    hg7Var.p(e3, true);
                }
                ku1Var4.h = eubVar;
                countDownLatch.countDown();
                return;
            case 14:
                o22 o22Var = (o22) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                s22 s22Var = (s22) o22Var.r;
                pv pvVar = s22Var.O;
                if (i27 == o22Var.f) {
                    if (i27 != -1) {
                        d89 adapter = pvVar.getAdapter();
                        o22 o22Var2 = s22Var.U;
                        if (adapter != o22Var2) {
                            pvVar.setAdapter(o22Var2);
                        }
                    }
                    o22Var.d = arrayList7;
                    o22Var.e = arrayList8;
                    o22Var.f();
                    return;
                }
                return;
            case 15:
                w52 w52Var = (w52) this.c;
                v52 v52Var = (v52) this.d;
                vp6 vp6Var = (vp6) this.e;
                int i28 = this.b;
                x52 x52Var = w52Var.T;
                ValueAnimator valueAnimator = x52Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                x52Var.b0 = null;
                w52Var.K = 0.0f;
                w52Var.f(v52Var, vp6Var, i28);
                w52Var.j();
                w52Var.i(x52Var.h0, false);
                return;
            case 16:
                sk.D(((uv5) this.c).e, (ave) this.d, new ri(this.b, (xb2) this.e, b));
                return;
            case 17:
                wu2 wu2Var = (wu2) this.c;
                bvb bvbVar3 = (bvb) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = wu2Var.M;
                if (bvbVar3 == null) {
                    ted tedVar = (ted) tLObject3;
                    wu2Var.getMessagesController().o4(tedVar.users, false);
                    wu2Var.getMessagesController().h4(tedVar.chats, false);
                    switch (i29) {
                        case 0:
                            wu2Var.N = tedVar.rules;
                            break;
                        case 1:
                            wu2Var.O = tedVar.rules;
                            break;
                        case 2:
                            wu2Var.P = tedVar.rules;
                            break;
                        case 3:
                            wu2Var.Q = tedVar.rules;
                            break;
                        case 4:
                            wu2Var.R = tedVar.rules;
                            break;
                        case 5:
                            wu2Var.U = tedVar.rules;
                            break;
                        case 6:
                            wu2Var.V = tedVar.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            wu2Var.W = tedVar.rules;
                            break;
                        case 8:
                            wu2Var.X = tedVar.rules;
                            break;
                        case 9:
                            wu2Var.S = tedVar.rules;
                            break;
                        case 11:
                            wu2Var.Y = tedVar.rules;
                            break;
                        case 12:
                            wu2Var.Z = tedVar.rules;
                            break;
                        case 13:
                            wu2Var.a0 = tedVar.rules;
                            break;
                        case 14:
                            wu2Var.T = tedVar.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                wu2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                aw2 aw2Var = (aw2) this.c;
                a89 a89Var = (a89) this.d;
                int i30 = this.b;
                ave aveVar = (ave) this.e;
                if (aw2Var.j != null) {
                    a89Var.setOnItemClickListener((o79) null);
                    a89Var.requestDisallowInterceptTouchEvent(true);
                    aw2Var.j = null;
                    aw2Var.m(pm.X(a89Var.getContext()));
                    aw2Var.i = false;
                    View view = aw2Var.h;
                    if (view instanceof p0b) {
                        p0b p0bVar = (p0b) view;
                        dsb sticker = p0bVar.getSticker();
                        o6a stickerPath = p0bVar.getStickerPath();
                        String W = n57.W(p0bVar.getSticker(), null, Integer.valueOf(aw2Var.r));
                        yv2 yv2Var = aw2Var.l;
                        aw2Var.j(sticker, stickerPath, W, yv2Var != null ? yv2Var.w1(false) : null, null, i30, p0bVar.H, p0bVar.getParentObject(), aw2Var.c0, 0);
                        p0bVar.setScaled(true);
                    } else if (view instanceof m0b) {
                        m0b m0bVar = (m0b) view;
                        dsb sticker2 = m0bVar.getSticker();
                        yv2 yv2Var2 = aw2Var.l;
                        aw2Var.j(sticker2, null, null, yv2Var2 != null ? yv2Var2.w1(false) : null, null, i30, false, m0bVar.getParentObject(), aveVar, 0);
                        m0bVar.setScaled(true);
                        aw2Var.i = m0bVar.h;
                    } else if (view instanceof ew2) {
                        ew2 ew2Var = (ew2) view;
                        dsb document = ew2Var.getDocument();
                        yv2 yv2Var3 = aw2Var.l;
                        aw2Var.j(document, null, null, yv2Var3 != null ? yv2Var3.w1(true) : null, ew2Var.getBotInlineResult(), i30, false, ew2Var.getBotInlineResult() != null ? ew2Var.getInlineBot() : ew2Var.getParentObject(), aveVar, 0);
                        if (i30 != 1 || aw2Var.m) {
                            ew2Var.setScaled(true);
                        }
                    } else if (view instanceof qy3) {
                        dsb document2 = ((qy3) view).getDocument();
                        if (document2 == null) {
                            return;
                        } else {
                            aw2Var.j(document2, null, n57.W(document2, null, Integer.valueOf(aw2Var.r)), null, null, i30, false, null, aveVar, 0);
                        }
                    } else if (view instanceof o14) {
                        pn span = ((o14) view).getSpan();
                        if (span != null) {
                            dsb dsbVar2 = span.document;
                            if (dsbVar2 == null) {
                                dsbVar2 = en.e(aw2Var.r, span.getDocumentId());
                            }
                            dsbVar = dsbVar2;
                        } else {
                            dsbVar = null;
                        }
                        if (dsbVar == null) {
                            return;
                        } else {
                            aw2Var.j(dsbVar, null, n57.W(dsbVar, null, Integer.valueOf(aw2Var.r)), null, null, i30, false, null, aveVar, 0);
                        }
                    } else {
                        if (!(view instanceof scb)) {
                            return;
                        }
                        Drawable drawable2 = ((scb) view).b;
                        dsb dsbVar3 = drawable2 instanceof en ? ((en) drawable2).e : null;
                        if (dsbVar3 == null) {
                            return;
                        } else {
                            aw2Var.j(dsbVar3, null, n57.W(dsbVar3, null, Integer.valueOf(aw2Var.r)), null, null, i30, false, null, aveVar, 0);
                        }
                    }
                    try {
                        aw2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    yv2 yv2Var4 = aw2Var.l;
                    if (yv2Var4 != null) {
                        yv2Var4.o0();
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
                uw9 uw9Var = (uw9) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                u85 u85Var = (u85) this.e;
                ArrayList arrayList10 = uw9Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - uw9Var.r0 >= 300) {
                    uw9Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = uw9Var.b();
                    boolean z3 = uw9Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    wb3 wb3Var = uw9Var.m0;
                    if (wb3Var != null) {
                        wb3Var.c = (int) (z4 ? 45L : 200L);
                        wb3Var.d = (int) (z4 ? 80L : 200L);
                        wb3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    uw9Var.K0 = !z3;
                    u85Var.setRightTextMargin(16);
                    String M0 = md6.M0(uw9Var.K0 ? 2131744862 : 2131744863, null);
                    boolean z5 = uw9Var.K0;
                    ek ekVar = u85Var.b;
                    ekVar.c(M0, true, z5);
                    ekVar.setVisibility(0);
                    uw9Var.s0 = null;
                    View view2 = (View) u85Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!uw9Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    uw9Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (uw9Var.K0) {
                        uw9Var.q(i37, max);
                        if (z4) {
                            pm.i3(new wz2(uw9Var, i36, b2), 350L);
                        } else {
                            uw9Var.g(i36);
                        }
                    } else {
                        uw9Var.g(i36);
                        uw9Var.p(i37, max);
                    }
                    fe3 fe3Var = uw9Var.t0;
                    if (fe3Var != null) {
                        pm.r(fe3Var);
                    }
                    if (!z4) {
                        uw9Var.q0 = false;
                        return;
                    }
                    uw9Var.q0 = true;
                    fe3 fe3Var2 = new fe3(uw9Var, view2, (byte) 10);
                    uw9Var.t0 = fe3Var2;
                    pm.i3(fe3Var2, 400L);
                    return;
                }
                return;
            case 21:
                uw9 uw9Var2 = (uw9) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = uw9Var2.w0;
                if (i38 == uw9Var2.h0 && (tLObject4 instanceof und)) {
                    und undVar = (und) tLObject4;
                    uw9Var2.w = undVar instanceof wnd ? ((wnd) undVar).messages.size() : undVar instanceof ynd ? ((ynd) undVar).count : 0;
                    uw9Var2.x = undVar.next_rate;
                    uw9Var2.H = str4;
                    rd7.w1(i39).o4(undVar.users, false);
                    rd7.w1(i39).h4(undVar.chats, false);
                    for (int i40 = 0; i40 < undVar.messages.size(); i40++) {
                        uw9Var2.y.add(new n57(i39, undVar.messages.get(i40), false, true));
                    }
                    ki3 ki3Var = uw9Var2.Y;
                    if (ki3Var != null) {
                        ki3Var.e(uw9Var2.H0 > 0, true);
                    }
                    uw9Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (zn3) this.d, (String) this.e, (byte[]) this.c);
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
                jlb jlbVar = (jlb) this.d;
                dk3 dk3Var = (dk3) this.e;
                String str5 = LaunchActivity.I1;
                jq7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", jlbVar.id);
                if (rd7.w1(launchActivity.S).C(bundle, dk3Var, null, null)) {
                    launchActivity.v0(new ku1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ er6(z79 z79Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = z79Var;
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
