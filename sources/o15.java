// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.RectF;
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
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o15 implements j47, e57, l2a, d96, moa, m71, fib, fub, ni1, pic, bi4, SuccessContinuation, on4, qn3 {
    public static volatile o15 b;
    public static volatile o15 d;
    public Object a;
    public static final Object c = new Object();
    public static final tkd e = new tkd(2);

    public o15(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                pje pjeVar = pje.c;
                fge fgeVar = new fge(new rhe[]{hof.h, e});
                Charset charset = oce.a;
                this.a = fgeVar;
                break;
            case 19:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new ik6();
                break;
            case 29:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static o15 F() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new o15((byte) 1);
                }
            }
        }
        o15 o15Var = d;
        r0f.h(o15Var);
        return o15Var;
    }

    @Override // d96
    public final void A() {
        ((lc0) this.a).a.invalidate();
    }

    @Override // j47
    public final boolean B(l47 l47Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((eb9) e9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((fr4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    public final lj C(float f, float f2, int i, int i2) {
        lj b2;
        lj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        rj0 rj0Var = (rj0) this.a;
        int min = Math.min(rj0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw vp7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(rj0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw vp7.a();
        }
        rj0 rj0Var2 = (rj0) this.a;
        mj mjVar = new mj(rj0Var2, max, max2, min, min2, f);
        int i4 = mjVar.e;
        int i5 = mjVar.c;
        int i6 = i4 + i5;
        int i7 = mjVar.f;
        int i8 = (i7 / 2) + mjVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !rj0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!rj0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (mjVar.a(iArr) && (b3 = mjVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (mjVar.a(iArr) && (b2 = mjVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = mjVar.b;
        if (arrayList.isEmpty()) {
            throw vp7.a();
        }
        return (lj) arrayList.get(0);
    }

    public final SparseIntArray E(long j) {
        return (SparseIntArray) ((ik6) this.a).f(j);
    }

    public final Set G() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final bi2 H() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (bi2 bi2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(bi2Var.b);
            arrayList2.add(bi2Var.c);
            arrayList3.add(bi2Var.d);
            arrayList4.add(bi2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        u0f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new bi2(iArr3, pxe.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), pxe.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), pxe.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public final float I(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        o15 o15Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                o15Var = this;
            } else {
                i12 = 0;
                o15Var = this;
                i13 = abs;
            }
            if (i12 == ((rj0) o15Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return vxe.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return vxe.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float J(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        rj0 rj0Var = (rj0) this.a;
        float I = I(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = rj0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = rj0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (I(i, i2, (int) (((i5 - i) * f2) + i), i6) + I) - 1.0f;
    }

    public final void K(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof nef) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean L(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((x7d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof nef) {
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

    @Override // j47
    public final void Q1(l47 l47Var) {
        d39 d39Var = ((ActionMenuView) this.a).L;
        if (d39Var != null) {
            d39Var.Q1(l47Var);
        }
    }

    @Override // fub
    public final boolean a() {
        trb trbVar;
        trb trbVar2;
        yh1 yh1Var = (yh1) this.a;
        trbVar = ((e) yh1Var).resourceProvider;
        if (trbVar == null) {
            return xrb.I.o();
        }
        trbVar2 = ((e) yh1Var).resourceProvider;
        return trbVar2.a();
    }

    @Override // fib
    public final int b(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // moa
    public final float c0() {
        os5 os5Var;
        os5Var = ((e) ((at0) this.a)).mSystemInsets;
        return b00.d(9.66f, eg0.f(os5Var.b), 0);
    }

    @Override // m71
    public final void clear() {
        ((a71) this.a).h0();
    }

    @Override // bi4
    public final boolean d(th4 th4Var) {
        return false;
    }

    @Override // ni1
    public final void d0(boolean z) {
        ((zrc) this.a).setLanguagePillHidden(z);
    }

    @Override // e57
    public final void f(l47 l47Var, boolean z) {
        ap apVar;
        bp bpVar = (bp) this.a;
        l47 k = l47Var.k();
        int i = 0;
        boolean z2 = k != l47Var;
        if (z2) {
            l47Var = k;
        }
        ap[] apVarArr = bpVar.V;
        int length = apVarArr != null ? apVarArr.length : 0;
        while (true) {
            if (i < length) {
                apVar = apVarArr[i];
                if (apVar != null && apVar.h == l47Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                apVar = null;
                break;
            }
        }
        if (apVar != null) {
            if (!z2) {
                bpVar.h(apVar, z);
            } else {
                bpVar.f(apVar.a, apVar, k);
                bpVar.h(apVar, true);
            }
        }
    }

    @Override // m71
    public final void g(u61 u61Var, d71 d71Var, boolean z) {
        HashSet hashSet;
        int i;
        a71 a71Var = (a71) this.a;
        if (u61Var == null) {
            if (d71Var != null) {
                a71Var.e0.i(d71Var);
                a71Var.N.e();
                a71Var.w0();
                return;
            }
            return;
        }
        if (a71Var.e0.j.size() > 0 || z) {
            e71 e71Var = a71Var.e0;
            HashSet hashSet2 = e71Var.j;
            HashSet hashSet3 = e71Var.l;
            long j = u61Var.a;
            SparseArray sparseArray = u61Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((v61) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        d71 d71Var2 = (d71) obj;
                        if (hashSet2.remove(d71Var2)) {
                            e71Var.k -= d71Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((v61) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        d71 d71Var3 = (d71) obj2;
                        if (hashSet2.add(d71Var3)) {
                            e71Var.k += d71Var3.c;
                        }
                    }
                }
            }
            e71Var.c();
            a71Var.N.e();
            a71Var.w0();
            return;
        }
        if (a71Var.H <= 0 || a71Var.getParentActivity() == null) {
            return;
        }
        u61Var.getClass();
        e71 e71Var2 = new e71(true);
        SparseArray sparseArray2 = u61Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = e71Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((v61) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((v61) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = e71Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((v61) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = e71Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((v61) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = e71Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((v61) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = e71Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((d71) arrayList3.get(i6));
            if (((d71) arrayList3.get(i6)).d == 0) {
                e71Var2.r += ((d71) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                e71Var2.s += ((d71) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((d71) arrayList4.get(i7));
            e71Var2.t += ((d71) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((d71) arrayList5.get(i8));
            e71Var2.u += ((d71) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((d71) arrayList6.get(i9));
            e71Var2.v += ((d71) arrayList6.get(i9)).c;
        }
        e71Var2.m = true;
        e71Var2.n = true;
        e71Var2.o = true;
        e71Var2.p = true;
        e71Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ta(b2));
        Collections.sort(arrayList4, new ta(b2));
        Collections.sort(arrayList5, new ta(b2));
        Collections.sort(arrayList6, new ta(b2));
        Collections.sort(e71Var2.h, new ta(b2));
        pf3 pf3Var = new pf3(a71Var, u61Var, e71Var2, new vz6((Object) a71Var, (Object) u61Var, (byte) 11));
        a71Var.a0 = pf3Var;
        a71Var.showDialog(pf3Var);
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        bx bxVar = (bx) this.a;
        return String.valueOf(Math.round((bxVar.a.getProgress() * (bxVar.c - r0)) + bxVar.b));
    }

    @Override // moa
    public final int h0() {
        os5 os5Var;
        os5Var = ((e) ((at0) this.a)).mSystemInsets;
        return os5Var.d;
    }

    @Override // fib
    public final long i(int i) {
        u0f.f(i == 0);
        return 0L;
    }

    @Override // l2a
    public final int i0() {
        bx bxVar = (bx) this.a;
        return bxVar.c - bxVar.b;
    }

    @Override // pic
    public final void invalidate() {
        ((fc2) ((wb2) this.a).b).invalidate();
    }

    @Override // on4
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        Object j = ((ao4) this.a).j(new l83(pn4Var, (byte) 0), kx2Var);
        return j == gy2.a ? j : edc.a;
    }

    @Override // d96
    public final boolean l() {
        return false;
    }

    @Override // ni1
    public final void l0(RectF rectF) {
        rectF.set(((zrc) this.a).R);
    }

    @Override // fib
    public final List m(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // d96
    public final boolean n(float f) {
        return false;
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        bx bxVar = (bx) this.a;
        int round = Math.round(((bxVar.c - r6) * f) + bxVar.b);
        if (round != qia.V0) {
            qia.V0 = round;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putInt("iv_font_size", qia.V0);
            edit.commit();
            bxVar.f.v0[0].getAdapter().E.clear();
            o oVar = bxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                dx dxVar = oVar.v0[i].c;
                ArrayList arrayList = dxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dxVar.M);
                Utilities.e.d(dxVar.M, 100L);
            }
            bxVar.invalidate();
        }
    }

    @Override // fib
    public final int q() {
        return 1;
    }

    @Override // bi4
    public final void r(a77 a77Var) {
        hp2 hp2Var = (hp2) this.a;
        hp2Var.t1.presentFragment(g1a.N(hp2Var.a, a77Var));
        hp2Var.dismiss();
    }

    @Override // fub
    public final boolean s() {
        return false;
    }

    @Override // moa
    public final void t(boolean z) {
        fm0 fm0Var = ((at0) this.a).s;
        if (fm0Var != null) {
            fm0Var.a(z, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        afa afaVar = (afa) obj;
        iz2 iz2Var = ((gz2) this.a).e;
        if (afaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        dz2 dz2Var = iz2.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{iz2Var.h(), iz2Var.m.h((s03) iz2Var.e.b, null)});
    }

    @Override // bi4
    public final boolean u() {
        return false;
    }

    @Override // m71
    public final void v() {
        a71 a71Var = (a71) this.a;
        e71 e71Var = a71Var.e0;
        if (e71Var == null || e71Var.j.size() <= 0) {
            return;
        }
        a71Var.e0.d();
        m61 m61Var = a71Var.N;
        if (m61Var != null) {
            m61Var.f(false);
            a71Var.N.e();
        }
    }

    @Override // fub
    public final void w(boolean z) {
        trb trbVar;
        trb trbVar2;
        yh1 yh1Var = (yh1) this.a;
        trbVar = ((e) yh1Var).resourceProvider;
        if (trbVar instanceof xh1) {
            trbVar2 = ((e) yh1Var).resourceProvider;
            yh1 yh1Var2 = ((xh1) trbVar2).a;
            yh1Var2.K = !yh1Var2.K;
            yh1Var2.j1();
            yh1Var2.f1(false);
        }
        yh1Var.a1(a(), false);
        yh1Var.f1(false);
    }

    @Override // ni1
    public final View w0() {
        return (zrc) this.a;
    }

    @Override // e57
    public final boolean x0(l47 l47Var) {
        Window.Callback callback;
        bp bpVar = (bp) this.a;
        if (l47Var != l47Var.k() || !bpVar.P || (callback = bpVar.f.getCallback()) == null || bpVar.a0) {
            return true;
        }
        callback.onMenuOpened(lq7.s1, l47Var);
        return true;
    }

    public final void y(bi2 bi2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = bi2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(bi2Var.e[0]), bi2Var);
    }

    public final float z(xi4 xi4Var, xi4 xi4Var2) {
        int i = (int) xi4Var.a;
        int i2 = (int) xi4Var.b;
        int i3 = (int) xi4Var2.a;
        int i4 = (int) xi4Var2.b;
        float J = J(i, i2, i3, i4);
        float J2 = J((int) xi4Var2.a, i4, (int) xi4Var.a, i2);
        return Float.isNaN(J) ? J2 / 7.0f : Float.isNaN(J2) ? J / 7.0f : (J + J2) / 14.0f;
    }

    @Override // d96
    public final void c() {
    }

    @Override // m71
    public final void dismiss() {
    }

    @Override // bi4
    public final void e() {
    }

    @Override // d96
    public final void p() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // d96
    public final void k(boolean z) {
    }

    @Override // bi4
    public final void h(a77 a77Var, View view, int i) {
    }

    public o15(dn5 dn5Var) {
        r0f.h(dn5Var);
        this.a = dn5Var;
    }

    public /* synthetic */ o15(Object obj) {
        this.a = obj;
    }
}
