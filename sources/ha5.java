// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ha5 implements be7, we7, mfa, zm0, b2b, p91, x8c, rk1, wd7, hyc, oo4, SuccessContinuation, du4, m58, o0b {
    public static volatile ha5 b;
    public static volatile ha5 d;
    public Object a;
    public static final Object c = new Object();
    public static final ntd e = new ntd(3);

    public ha5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                j0f j0fVar = j0f.c;
                grd grdVar = new grd((Object) new lye[]{uq5.e, e}, (byte) 9);
                Charset charset = ite.a;
                this.a = grdVar;
                break;
            case 18:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new cu6();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static void r(re3 re3Var, ita itaVar) {
        String str = itaVar.a;
        if (str != null) {
            re3Var.y("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        re3Var.y("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        re3Var.y("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        re3Var.y("Accept", "application/json");
        re3Var.y("X-CRASHLYTICS-DEVICE-MODEL", itaVar.b);
        String str2 = itaVar.c;
        if (str2 != null) {
            re3Var.y("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = itaVar.d;
        if (str3 != null) {
            re3Var.y("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = itaVar.e.c().a;
        if (str4 != null) {
            re3Var.y("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static ha5 u() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new ha5((byte) 1);
                }
            }
        }
        ha5 ha5Var = d;
        mif.h(ha5Var);
        return ha5Var;
    }

    public static HashMap y(ita itaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", itaVar.h);
        hashMap.put("display_version", itaVar.g);
        hashMap.put("source", Integer.toString(itaVar.i));
        String str = itaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject A(tt5 tt5Var) {
        String str = (String) this.a;
        int i = tt5Var.b;
        ipf ipfVar = ipf.d;
        ipfVar.w4("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = tt5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e2) {
                ipfVar.z4("Failed to parse settings JSON from ".concat(str), e2);
                ipfVar.z4("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (ipfVar.C1(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public final fl2 B() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (fl2 fl2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(fl2Var.b);
            arrayList2.add(fl2Var.c);
            arrayList3.add(fl2Var.d);
            arrayList4.add(fl2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        nif.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new fl2(iArr3, tef.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), tef.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), tef.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public final void C(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof ivf) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    @Override // zm0
    public final int C1() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return j6c.p1(id0Var.f0, nn0Var.a(nn0Var.b));
    }

    @Override // rk1
    public final void D(boolean z) {
        ((v8d) this.a).setLanguagePillHidden(z);
    }

    public final boolean E(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((wod.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof ivf) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // wd7
    public final Paint.FontMetricsInt F() {
        return ((d42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // zm0
    public final int G0() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return lq2.f(id0Var.f0, 352321535, nn0Var.a(nn0Var.d));
    }

    @Override // b2b
    public final float H() {
        u16 u16Var;
        u16Var = ((e) ((xu0) this.a)).mSystemInsets;
        return y40.d(9.66f, zh0.h(u16Var.b), 0);
    }

    @Override // b2b
    public final int I() {
        u16 u16Var;
        u16Var = ((e) ((xu0) this.a)).mSystemInsets;
        return u16Var.d;
    }

    @Override // rk1
    public final void J(RectF rectF) {
        rectF.set(((v8d) this.a).W);
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // rk1
    public final View L() {
        return (v8d) this.a;
    }

    @Override // zm0
    public final int O() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return lq2.f(id0Var.f0, 553648127, nn0Var.a(nn0Var.c));
    }

    @Override // we7
    public final boolean P(de7 de7Var) {
        Window.Callback callback;
        cq cqVar = (cq) this.a;
        if (de7Var != de7Var.k() || !cqVar.S || (callback = cqVar.f.getCallback()) == null || cqVar.d0) {
            return true;
        }
        callback.onMenuOpened(v18.s1, de7Var);
        return true;
    }

    @Override // wd7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        d42 d42Var = (d42) this.a;
        if (d42Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d42Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                m14.l(spannableStringBuilder, d42Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            d42Var.i0().setText(spannableStringBuilder);
            d42Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // x8c
    public final boolean a() {
        f6c f6cVar;
        f6c f6cVar2;
        ck1 ck1Var = (ck1) this.a;
        f6cVar = ((e) ck1Var).resourceProvider;
        if (f6cVar == null) {
            return j6c.I.o();
        }
        f6cVar2 = ((e) ck1Var).resourceProvider;
        return f6cVar2.a();
    }

    @Override // oo4
    public final boolean b(ho4 ho4Var) {
        return false;
    }

    @Override // m58
    public final void b1(Object obj) {
        ef6 ef6Var = (ef6) obj;
        dl3 dl3Var = (dl3) this.a;
        if (ef6Var == null || !dl3Var.v0) {
            return;
        }
        cq4.f(dl3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // be7
    public final void c1(de7 de7Var) {
        it8 it8Var = ((ActionMenuView) this.a).O;
        if (it8Var != null) {
            it8Var.c1(de7Var);
        }
    }

    @Override // p91
    public final void clear() {
        ((c91) this.a).p0();
    }

    @Override // du4
    public final Object d(eu4 eu4Var, v03 v03Var) {
        Object d2 = ((bb4) this.a).d(new ac3(eu4Var, (byte) 0), v03Var);
        return d2 == r13.a ? d2 : fsc.a;
    }

    @Override // p91
    public final void e(w81 w81Var, f91 f91Var, boolean z) {
        HashSet hashSet;
        int i;
        c91 c91Var = (c91) this.a;
        if (w81Var == null) {
            if (f91Var != null) {
                c91Var.h0.i(f91Var);
                c91Var.Q.e();
                c91Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (c91Var.h0.j.size() > 0 || z) {
            g91 g91Var = c91Var.h0;
            HashSet hashSet2 = g91Var.j;
            HashSet hashSet3 = g91Var.l;
            long j = w81Var.a;
            SparseArray sparseArray = w81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((x81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        f91 f91Var2 = (f91) obj;
                        if (hashSet2.remove(f91Var2)) {
                            g91Var.k -= f91Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((x81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        f91 f91Var3 = (f91) obj2;
                        if (hashSet2.add(f91Var3)) {
                            g91Var.k += f91Var3.c;
                        }
                    }
                }
            }
            g91Var.c();
            c91Var.Q.e();
            c91Var.F0();
            return;
        }
        if (c91Var.K <= 0 || c91Var.getParentActivity() == null) {
            return;
        }
        w81Var.getClass();
        g91 g91Var2 = new g91(true);
        SparseArray sparseArray2 = w81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = g91Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((x81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((x81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = g91Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((x81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = g91Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((x81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = g91Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((x81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = g91Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((f91) arrayList3.get(i6));
            if (((f91) arrayList3.get(i6)).d == 0) {
                g91Var2.r += ((f91) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                g91Var2.s += ((f91) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((f91) arrayList4.get(i7));
            g91Var2.t += ((f91) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((f91) arrayList5.get(i8));
            g91Var2.u += ((f91) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((f91) arrayList6.get(i9));
            g91Var2.v += ((f91) arrayList6.get(i9)).c;
        }
        g91Var2.m = true;
        g91Var2.n = true;
        g91Var2.o = true;
        g91Var2.p = true;
        g91Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(g91Var2.h, new wa(b2));
        nk3 nk3Var = new nk3(c91Var, w81Var, g91Var2, new yk2(c91Var, w81Var, z2, (byte) 12));
        c91Var.d0 = nk3Var;
        c91Var.showDialog(nk3Var);
    }

    @Override // we7
    public final void f(de7 de7Var, boolean z) {
        bq bqVar;
        cq cqVar = (cq) this.a;
        de7 k = de7Var.k();
        int i = 0;
        boolean z2 = k != de7Var;
        if (z2) {
            de7Var = k;
        }
        bq[] bqVarArr = cqVar.Y;
        int length = bqVarArr != null ? bqVarArr.length : 0;
        while (true) {
            if (i < length) {
                bqVar = bqVarArr[i];
                if (bqVar != null && bqVar.h == de7Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                bqVar = null;
                break;
            }
        }
        if (bqVar != null) {
            if (!z2) {
                cqVar.h(bqVar, z);
            } else {
                cqVar.f(bqVar.a, bqVar, k);
                cqVar.h(bqVar, true);
            }
        }
    }

    @Override // mfa
    public final int g0() {
        ay ayVar = (ay) this.a;
        return ayVar.c - ayVar.b;
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        ay ayVar = (ay) this.a;
        return String.valueOf(Math.round((ayVar.a.getProgress() * (ayVar.c - r0)) + ayVar.b));
    }

    @Override // oo4
    public final void h(ug7 ug7Var) {
        ns2 ns2Var = (ns2) this.a;
        ns2Var.s1.presentFragment(dea.M(ns2Var.a, ug7Var));
        ns2Var.dismiss();
    }

    @Override // x8c
    public final boolean i() {
        return false;
    }

    @Override // hyc
    public final void invalidate() {
        ((bf2) ((se2) this.a).b).invalidate();
    }

    @Override // zm0
    public final int j() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return j6c.p1(id0Var.f0, nn0Var.a(nn0Var.e));
    }

    @Override // oo4
    public final boolean k() {
        return false;
    }

    @Override // p91
    public final void l() {
        c91 c91Var = (c91) this.a;
        g91 g91Var = c91Var.h0;
        if (g91Var == null || g91Var.j.size() <= 0) {
            return;
        }
        c91Var.h0.d();
        o81 o81Var = c91Var.Q;
        if (o81Var != null) {
            o81Var.f(false);
            c91Var.Q.e();
        }
    }

    @Override // x8c
    public final void m(boolean z) {
        f6c f6cVar;
        f6c f6cVar2;
        ck1 ck1Var = (ck1) this.a;
        f6cVar = ((e) ck1Var).resourceProvider;
        if (f6cVar instanceof bk1) {
            f6cVar2 = ((e) ck1Var).resourceProvider;
            ck1 ck1Var2 = ((bk1) f6cVar2).a;
            ck1Var2.N = !ck1Var2.N;
            ck1Var2.s1();
            ck1Var2.o1(false);
        }
        ck1Var.j1(a(), false);
        ck1Var.o1(false);
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        ay ayVar = (ay) this.a;
        int round = Math.round(((ayVar.c - r6) * f) + ayVar.b);
        if (round != hwa.V0) {
            hwa.V0 = round;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putInt("iv_font_size", hwa.V0);
            edit.commit();
            ayVar.f.y0[0].getAdapter().H.clear();
            o oVar = ayVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                dy dyVar = oVar.y0[i].c;
                ArrayList arrayList = dyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dyVar.P);
                Utilities.e.c(dyVar.P, 100L);
            }
            ayVar.invalidate();
        }
    }

    @Override // zm0
    public final float n1() {
        return 0.0f;
    }

    @Override // zm0
    public final int o1() {
        return 0;
    }

    @Override // b2b
    public final void p(boolean z) {
        fo0 fo0Var = ((xu0) this.a).s;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
    }

    public final void q(fl2 fl2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = fl2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(fl2Var.e[0]), fl2Var);
    }

    public final SparseIntArray t(long j) {
        return (SparseIntArray) ((cu6) this.a).f(j);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        nsa nsaVar = (nsa) obj;
        t23 t23Var = ((r23) this.a).e;
        if (nsaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        o23 o23Var = t23.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{t23Var.h(), t23Var.m.h((d43) t23Var.e.b, null)});
    }

    public final StringBuilder v() {
        x1 x1Var = (x1) this.a;
        if (!(x1Var instanceof gd8)) {
            return null;
        }
        StringBuilder sb = ((gd8) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // be7
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((pf9) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((wx4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    public final Set z() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override // zm0
    public final int z0() {
        return 0;
    }

    @Override // oo4
    public final void c() {
    }

    @Override // p91
    public final void dismiss() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // wd7
    public final void X(String str) {
    }

    public /* synthetic */ ha5(Object obj, Object obj2) {
        this.a = obj;
    }

    @Override // wd7
    public final void Q(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // oo4
    public final void g(ug7 ug7Var, View view, int i) {
    }

    @Override // wd7
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ ha5(Object obj) {
        this.a = obj;
    }
}
