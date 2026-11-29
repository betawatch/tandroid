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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p15 implements b47, w47, m1a, v86, ona, m81, ihb, ktb, lj1, shc, ei4, SuccessContinuation, pn4, ko3 {
    public static volatile p15 b;
    public static volatile p15 d;
    public Object a;
    public static final Object c = new Object();
    public static final njd e = new njd(2);

    public p15(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                jie jieVar = jie.c;
                zee zeeVar = new zee(new lge[]{bnf.h, e});
                Charset charset = ibe.a;
                this.a = zeeVar;
                break;
            case 19:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new zj6();
                break;
            case 29:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static p15 F() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new p15((byte) 1);
                }
            }
        }
        p15 p15Var = d;
        hze.h(p15Var);
        return p15Var;
    }

    @Override // v86
    public final void A() {
        ((ld0) this.a).a.invalidate();
    }

    @Override // b47
    public final boolean B(d47 d47Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ha9) e9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((fr4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    public final lk C(float f, float f2, int i, int i2) {
        lk b2;
        lk b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        rk0 rk0Var = (rk0) this.a;
        int min = Math.min(rk0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw yo7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(rk0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw yo7.a();
        }
        rk0 rk0Var2 = (rk0) this.a;
        mk mkVar = new mk(rk0Var2, max, max2, min, min2, f);
        int i4 = mkVar.e;
        int i5 = mkVar.c;
        int i6 = i4 + i5;
        int i7 = mkVar.f;
        int i8 = (i7 / 2) + mkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !rk0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!rk0Var2.b(i11, i10)) {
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
                    if (mkVar.a(iArr) && (b3 = mkVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (mkVar.a(iArr) && (b2 = mkVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = mkVar.b;
        if (arrayList.isEmpty()) {
            throw yo7.a();
        }
        return (lk) arrayList.get(0);
    }

    public final SparseIntArray E(long j) {
        return (SparseIntArray) ((zj6) this.a).f(j);
    }

    public final Set G() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final zi2 H() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (zi2 zi2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(zi2Var.b);
            arrayList2.add(zi2Var.c);
            arrayList3.add(zi2Var.d);
            arrayList4.add(zi2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        kze.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new zi2(iArr3, dwe.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), dwe.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), dwe.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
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
        p15 p15Var;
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
                p15Var = this;
            } else {
                i12 = 0;
                p15Var = this;
                i13 = abs;
            }
            if (i12 == ((rk0) p15Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return nwe.b(i20, i21, i5, i6);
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
            return nwe.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float J(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        rk0 rk0Var = (rk0) this.a;
        float I = I(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = rk0Var.a;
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
            int i10 = rk0Var.b;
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
        if ((serviceConnection instanceof hdf) || !concurrentHashMap.containsKey(serviceConnection)) {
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
                if ((r6d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof hdf) {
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

    @Override // b47
    public final void Q1(d47 d47Var) {
        e29 e29Var = ((ActionMenuView) this.a).L;
        if (e29Var != null) {
            e29Var.Q1(d47Var);
        }
    }

    @Override // ktb
    public final boolean a() {
        wqb wqbVar;
        wqb wqbVar2;
        wi1 wi1Var = (wi1) this.a;
        wqbVar = ((e) wi1Var).resourceProvider;
        if (wqbVar == null) {
            return brb.I.o();
        }
        wqbVar2 = ((e) wi1Var).resourceProvider;
        return wqbVar2.a();
    }

    @Override // ihb
    public final int b(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // ona
    public final float c0() {
        gs5 gs5Var;
        gs5Var = ((e) ((au0) this.a)).mSystemInsets;
        return b10.d(9.66f, fh0.f(gs5Var.b), 0);
    }

    @Override // m81
    public final void clear() {
        ((z71) this.a).i0();
    }

    @Override // ei4
    public final boolean d(wh4 wh4Var) {
        return false;
    }

    @Override // lj1
    public final void d0(boolean z) {
        ((zqc) this.a).setLanguagePillHidden(z);
    }

    @Override // w47
    public final void f(d47 d47Var, boolean z) {
        aq aqVar;
        bq bqVar = (bq) this.a;
        d47 k = d47Var.k();
        int i = 0;
        boolean z2 = k != d47Var;
        if (z2) {
            d47Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        int length = aqVarArr != null ? aqVarArr.length : 0;
        while (true) {
            if (i < length) {
                aqVar = aqVarArr[i];
                if (aqVar != null && aqVar.h == d47Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                aqVar = null;
                break;
            }
        }
        if (aqVar != null) {
            if (!z2) {
                bqVar.h(aqVar, z);
            } else {
                bqVar.f(aqVar.a, aqVar, k);
                bqVar.h(aqVar, true);
            }
        }
    }

    @Override // m81
    public final void g(t71 t71Var, c81 c81Var, boolean z) {
        HashSet hashSet;
        int i;
        z71 z71Var = (z71) this.a;
        if (t71Var == null) {
            if (c81Var != null) {
                z71Var.e0.i(c81Var);
                z71Var.N.e();
                z71Var.x0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (z71Var.e0.j.size() > 0 || z) {
            d81 d81Var = z71Var.e0;
            HashSet hashSet2 = d81Var.j;
            HashSet hashSet3 = d81Var.l;
            long j = t71Var.a;
            SparseArray sparseArray = t71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((u71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        c81 c81Var2 = (c81) obj;
                        if (hashSet2.remove(c81Var2)) {
                            d81Var.k -= c81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((u71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        c81 c81Var3 = (c81) obj2;
                        if (hashSet2.add(c81Var3)) {
                            d81Var.k += c81Var3.c;
                        }
                    }
                }
            }
            d81Var.c();
            z71Var.N.e();
            z71Var.x0();
            return;
        }
        if (z71Var.H <= 0 || z71Var.getParentActivity() == null) {
            return;
        }
        t71Var.getClass();
        d81 d81Var2 = new d81(true);
        SparseArray sparseArray2 = t71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = d81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((u71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((u71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = d81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((u71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = d81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((u71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = d81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((u71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = d81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((c81) arrayList3.get(i6));
            if (((c81) arrayList3.get(i6)).d == 0) {
                d81Var2.r += ((c81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                d81Var2.s += ((c81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((c81) arrayList4.get(i7));
            d81Var2.t += ((c81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((c81) arrayList5.get(i8));
            d81Var2.u += ((c81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((c81) arrayList6.get(i9));
            d81Var2.v += ((c81) arrayList6.get(i9)).c;
        }
        d81Var2.m = true;
        d81Var2.n = true;
        d81Var2.o = true;
        d81Var2.p = true;
        d81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ta(b2));
        Collections.sort(arrayList4, new ta(b2));
        Collections.sort(arrayList5, new ta(b2));
        Collections.sort(arrayList6, new ta(b2));
        Collections.sort(d81Var2.h, new ta(b2));
        mg3 mg3Var = new mg3(z71Var, t71Var, d81Var2, new si2(z71Var, t71Var, z2, (byte) 13));
        z71Var.a0 = mg3Var;
        z71Var.showDialog(mg3Var);
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        cy cyVar = (cy) this.a;
        return String.valueOf(Math.round((cyVar.a.getProgress() * (cyVar.c - r0)) + cyVar.b));
    }

    @Override // ona
    public final int h0() {
        gs5 gs5Var;
        gs5Var = ((e) ((au0) this.a)).mSystemInsets;
        return gs5Var.d;
    }

    @Override // ihb
    public final long i(int i) {
        kze.f(i == 0);
        return 0L;
    }

    @Override // m1a
    public final int i0() {
        cy cyVar = (cy) this.a;
        return cyVar.c - cyVar.b;
    }

    @Override // shc
    public final void invalidate() {
        ((bd2) ((sc2) this.a).b).invalidate();
    }

    @Override // pn4
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        Object j = ((pk4) this.a).j(new h93(qn4Var, (byte) 0), fy2Var);
        return j == bz2.a ? j : icc.a;
    }

    @Override // v86
    public final boolean l() {
        return false;
    }

    @Override // lj1
    public final void l0(RectF rectF) {
        rectF.set(((zqc) this.a).R);
    }

    @Override // ihb
    public final List m(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // v86
    public final boolean n(float f) {
        return false;
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        cy cyVar = (cy) this.a;
        int round = Math.round(((cyVar.c - r6) * f) + cyVar.b);
        if (round != rha.V0) {
            rha.V0 = round;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putInt("iv_font_size", rha.V0);
            edit.commit();
            cyVar.f.v0[0].getAdapter().E.clear();
            o oVar = cyVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ey eyVar = oVar.v0[i].c;
                ArrayList arrayList = eyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(eyVar.M);
                Utilities.e.d(eyVar.M, 100L);
            }
            cyVar.invalidate();
        }
    }

    @Override // ihb
    public final int q() {
        return 1;
    }

    @Override // ei4
    public final void r(s67 s67Var) {
        dq2 dq2Var = (dq2) this.a;
        dq2Var.t1.presentFragment(h0a.N(dq2Var.a, s67Var));
        dq2Var.dismiss();
    }

    @Override // ktb
    public final boolean s() {
        return false;
    }

    @Override // ona
    public final void t(boolean z) {
        fn0 fn0Var = ((au0) this.a).s;
        if (fn0Var != null) {
            fn0Var.a(z, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        aea aeaVar = (aea) obj;
        d03 d03Var = ((b03) this.a).e;
        if (aeaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        yz2 yz2Var = d03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{d03Var.h(), d03Var.m.h((n13) d03Var.e.b, null)});
    }

    @Override // ei4
    public final boolean u() {
        return false;
    }

    @Override // m81
    public final void v() {
        z71 z71Var = (z71) this.a;
        d81 d81Var = z71Var.e0;
        if (d81Var == null || d81Var.j.size() <= 0) {
            return;
        }
        z71Var.e0.d();
        l71 l71Var = z71Var.N;
        if (l71Var != null) {
            l71Var.f(false);
            z71Var.N.e();
        }
    }

    @Override // ktb
    public final void w(boolean z) {
        wqb wqbVar;
        wqb wqbVar2;
        wi1 wi1Var = (wi1) this.a;
        wqbVar = ((e) wi1Var).resourceProvider;
        if (wqbVar instanceof vi1) {
            wqbVar2 = ((e) wi1Var).resourceProvider;
            wi1 wi1Var2 = ((vi1) wqbVar2).a;
            wi1Var2.K = !wi1Var2.K;
            wi1Var2.k1();
            wi1Var2.g1(false);
        }
        wi1Var.b1(a(), false);
        wi1Var.g1(false);
    }

    @Override // lj1
    public final View w0() {
        return (zqc) this.a;
    }

    @Override // w47
    public final boolean x0(d47 d47Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (d47Var != d47Var.k() || !bqVar.P || (callback = bqVar.f.getCallback()) == null || bqVar.a0) {
            return true;
        }
        callback.onMenuOpened(op7.s1, d47Var);
        return true;
    }

    public final void y(zi2 zi2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = zi2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(zi2Var.e[0]), zi2Var);
    }

    public final float z(zi4 zi4Var, zi4 zi4Var2) {
        int i = (int) zi4Var.a;
        int i2 = (int) zi4Var.b;
        int i3 = (int) zi4Var2.a;
        int i4 = (int) zi4Var2.b;
        float J = J(i, i2, i3, i4);
        float J2 = J((int) zi4Var2.a, i4, (int) zi4Var.a, i2);
        return Float.isNaN(J) ? J2 / 7.0f : Float.isNaN(J2) ? J / 7.0f : (J + J2) / 14.0f;
    }

    @Override // v86
    public final void c() {
    }

    @Override // m81
    public final void dismiss() {
    }

    @Override // ei4
    public final void e() {
    }

    @Override // v86
    public final void p() {
    }

    @Override // m1a
    public final void x() {
    }

    @Override // v86
    public final void k(boolean z) {
    }

    @Override // ei4
    public final void h(s67 s67Var, View view, int i) {
    }

    public p15(um5 um5Var) {
        hze.h(um5Var);
        this.a = um5Var;
    }

    public /* synthetic */ p15(Object obj) {
        this.a = obj;
    }
}
