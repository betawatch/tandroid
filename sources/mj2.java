// default package

import android.net.Uri;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public mj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(zf9 zf9Var, boolean z) {
        RecyclerView.n(zf9Var);
        if (zf9Var.e(TLObject.FLAG_14)) {
            zf9Var.p(0, TLObject.FLAG_14);
            qpc.l(zf9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            df9 df9Var = recyclerView.x;
            if (df9Var != null) {
                df9Var.A(zf9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(zf9Var);
            }
        }
        zf9Var.t = null;
        rf9 rf9Var = (rf9) this.g;
        if (rf9Var == null) {
            rf9Var = new rf9();
            this.g = rf9Var;
        }
        int i = zf9Var.f;
        ArrayList arrayList = rf9Var.b(i).a;
        if (((qf9) rf9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        zf9Var.o();
        arrayList.add(zf9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        wf9 wf9Var = recyclerView.v0;
        if (i >= 0 && i < wf9Var.b()) {
            return !wf9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = gp9.m(i, "invalid position ", ". State item count is ");
        m.append(wf9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final mj2 c(z10 z10Var) {
        return new mj2((sr4) this.c, (sr4) this.d, this.a, this.b, z10Var, (r30) this.f, (j0c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((sr4) this.c).t, "audio/raw");
    }

    public final void e(df9 df9Var, df9 df9Var2) {
        ((ArrayList) this.c).clear();
        f();
        rf9 rf9Var = (rf9) this.g;
        if (rf9Var == null) {
            rf9Var = new rf9();
            this.g = rf9Var;
        }
        if (df9Var != null) {
            rf9Var.b--;
        }
        if (rf9Var.b == 0) {
            rf9Var.a();
        }
        if (df9Var2 != null) {
            rf9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        po poVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = poVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        poVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((zf9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zf9 V = RecyclerView.V(view);
        if (V.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (V.k()) {
            V.p.l(V);
        } else if (V.s()) {
            V.l &= -33;
        }
        i(V);
        if (recyclerView.d0 == null || V.i()) {
            return;
        }
        recyclerView.d0.f(V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(zf9 zf9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        po poVar = recyclerView.u0;
        boolean k = zf9Var.k();
        View view = zf9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(zf9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (zf9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + zf9Var + recyclerView.D());
        }
        if (zf9Var.r()) {
            ih6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((zf9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = qpc.a;
            if (view.hasTransientState()) {
                z = true;
                if (zf9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || zf9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = zf9Var.c;
                            if (poVar.b != null) {
                                int i2 = poVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (poVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((zf9) arrayList.get(i4)).c;
                                if (poVar.b == null) {
                                    break;
                                }
                                int i6 = poVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (poVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, zf9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(zf9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.v(zf9Var);
                if (r5 && !z3 && z) {
                    zf9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (zf9Var.i()) {
        }
        recyclerView.f.v(zf9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        if9 if9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zf9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (if9Var = recyclerView.d0) != null && !if9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
            return;
        }
        if (V.h() && !V.j() && !recyclerView.x.b) {
            ih6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
            return;
        }
        V.p = this;
        V.q = false;
        ((ArrayList) this.c).add(V);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zf9 k(int i, long j) {
        zf9 zf9Var;
        int i2;
        int i3;
        zf9 zf9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        lf9 lf9Var;
        zf9 zf9Var3;
        View view;
        zf9 zf9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        wf9 wf9Var = recyclerView.v0;
        if (i < 0 || i >= wf9Var.b()) {
            StringBuilder o = ku2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(wf9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (wf9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        zf9Var2 = (zf9) ((ArrayList) this.d).get(i7);
                        if (!zf9Var2.s() && zf9Var2.c() == i) {
                            zf9Var2.a(32);
                            zf9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            zf9 zf9Var5 = (zf9) ((ArrayList) this.d).get(i8);
                            if (!zf9Var5.s()) {
                                zf9Var = null;
                                i2 = 1;
                                if (zf9Var5.e == c) {
                                    zf9Var5.a(32);
                                    zf9Var2 = zf9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            zf9Var = null;
            i2 = 1;
            zf9Var2 = null;
            i3 = zf9Var2 != null ? i2 : 0;
        } else {
            zf9Var = null;
            i2 = 1;
            i3 = 0;
            zf9Var2 = null;
        }
        if (zf9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                zf9Var4 = (zf9) arrayList.get(i9);
                if (!zf9Var4.s() && zf9Var4.c() == i && !zf9Var4.h() && (wf9Var.g || !zf9Var4.j())) {
                    zf9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = zf9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                zf9 V = RecyclerView.V(view);
                if (V.c() == i && !V.h() && !V.j()) {
                    break;
                }
                i10++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size4) {
                        zf9Var4 = zf9Var;
                        break;
                    }
                    zf9Var4 = (zf9) arrayList2.get(i11);
                    if (!zf9Var4.h() && zf9Var4.c() == i && !zf9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                zf9 V2 = RecyclerView.V(view);
                x27 x27Var = recyclerView.e;
                xi2 xi2Var = (xi2) x27Var.c;
                int indexOfChild = ((RecyclerView) ((tf8) x27Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ih6.h(view, "view is not a child, cannot hide ");
                    return zf9Var;
                }
                if (!xi2Var.x(indexOfChild)) {
                    odc.e(view, "trying to unhide a view that was not hidden");
                    return zf9Var;
                }
                xi2Var.a(indexOfChild);
                x27Var.A0(view);
                x27 x27Var2 = recyclerView.e;
                xi2 xi2Var2 = (xi2) x27Var2.c;
                int indexOfChild2 = ((RecyclerView) ((tf8) x27Var2.b).b).indexOfChild(view);
                int u = (indexOfChild2 == -1 || xi2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - xi2Var2.u(indexOfChild2);
                if (u == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    odc.h(sb, recyclerView.D());
                    return zf9Var;
                }
                recyclerView.e.B(u);
                j(view);
                V2.a(8224);
                zf9Var4 = V2;
            }
            if (zf9Var4 != null) {
                if (zf9Var4.j()) {
                    i6 = wf9Var.g;
                } else {
                    int i12 = zf9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + zf9Var4 + recyclerView.D());
                    }
                    if (wf9Var.g || recyclerView.x.d(zf9Var4.c) == zf9Var4.f) {
                        df9 df9Var = recyclerView.x;
                        if (!df9Var.b || zf9Var4.e == df9Var.c(zf9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    zf9Var4.a(4);
                    if (zf9Var4.k()) {
                        recyclerView.removeDetachedView(zf9Var4.a, false);
                        zf9Var4.p.l(zf9Var4);
                    } else if (zf9Var4.s()) {
                        zf9Var4.l &= -33;
                    }
                    i(zf9Var4);
                    zf9Var2 = zf9Var;
                } else {
                    zf9Var2 = zf9Var4;
                    i3 = i2;
                }
            } else {
                zf9Var2 = zf9Var4;
            }
        }
        if (zf9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = ku2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(wf9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            df9 df9Var2 = recyclerView.x;
            if (df9Var2.b) {
                long c2 = df9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        zf9 zf9Var6 = (zf9) arrayList.get(size5);
                        long j3 = zf9Var6.e;
                        View view2 = zf9Var6.a;
                        if (j3 == c2 && !zf9Var6.s()) {
                            if (d == zf9Var6.f) {
                                zf9Var6.a(32);
                                if (zf9Var6.j() && !wf9Var.g) {
                                    zf9Var6.p(2, 14);
                                }
                                zf9Var2 = zf9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                zf9 V3 = RecyclerView.V(view2);
                                V3.p = null;
                                V3.q = false;
                                V3.l &= -33;
                                i(V3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            zf9 zf9Var7 = (zf9) arrayList2.get(size6);
                            if (zf9Var7.e != c2 || zf9Var7.f()) {
                                size6--;
                            } else if (d == zf9Var7.f) {
                                arrayList2.remove(size6);
                                zf9Var2 = zf9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        zf9Var2 = null;
                    }
                }
                if (zf9Var2 != null) {
                    zf9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (zf9Var2 == null) {
                rf9 rf9Var = (rf9) this.g;
                if (rf9Var == null) {
                    rf9Var = new rf9();
                    this.g = rf9Var;
                }
                qf9 qf9Var = (qf9) rf9Var.a.get(d);
                if (qf9Var != null) {
                    ArrayList arrayList5 = qf9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((zf9) arrayList5.get(size7)).f()) {
                                zf9Var3 = (zf9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                zf9Var3 = null;
                if (zf9Var3 != null) {
                    zf9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                zf9Var2 = zf9Var3;
            }
            if (zf9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((rf9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                zf9Var = null;
                zf9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(zf9Var2.a);
                if (K != null) {
                    zf9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                qf9 b = ((rf9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                zf9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = zf9Var2.a;
        if (i3 != 0 && !wf9Var.g && zf9Var2.e(TLObject.FLAG_13)) {
            zf9Var2.p(0, TLObject.FLAG_13);
            if (wf9Var.j) {
                recyclerView.r0(zf9Var2, recyclerView.d0.l(wf9Var, zf9Var2, if9.b(zf9Var2) | TLObject.FLAG_12, zf9Var2.d()));
            }
        }
        if (wf9Var.g && zf9Var2.g()) {
            zf9Var2.g = i;
        } else if (!zf9Var2.g() || (zf9Var2.l & 2) != 0 || zf9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            zf9Var2.t = recyclerView;
            int i13 = zf9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((rf9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        lf9Var = (lf9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(lf9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        lf9Var = (lf9) layoutParams;
                    } else {
                        lf9Var = (lf9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(lf9Var);
                    }
                    lf9Var.a = zf9Var2;
                    lf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return zf9Var2;
                }
            }
            df9 df9Var3 = recyclerView.x;
            df9Var3.getClass();
            zf9Var2.c = f3;
            if (df9Var3.b) {
                zf9Var2.e = df9Var3.c(f3);
            }
            zf9Var2.p(i2, 519);
            int i14 = t9c.a;
            Trace.beginSection("RV OnBindView");
            df9Var3.u(zf9Var2, f3, zf9Var2.d());
            ArrayList arrayList6 = zf9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            zf9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof lf9) {
                ((lf9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            qf9 b2 = ((rf9) this.g).b(zf9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = qpc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = qpc.e(view3);
                Object r4Var = e == null ? zf9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    zf9Var2.a(TLObject.FLAG_14);
                    qpc.l(view3, recyclerView.C0.e);
                }
            }
            if (wf9Var.g) {
                zf9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            lf9Var.a = zf9Var2;
            lf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return zf9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        lf9Var.a = zf9Var2;
        lf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return zf9Var2;
    }

    public final void l(zf9 zf9Var) {
        if (zf9Var.q) {
            ((ArrayList) this.d).remove(zf9Var);
        } else {
            ((ArrayList) this.c).remove(zf9Var);
        }
        zf9Var.p = null;
        zf9Var.q = false;
        zf9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        kf9 kf9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (kf9Var != null ? kf9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public mj2(sr4 sr4Var, sr4 sr4Var2, int i, int i2, z10 z10Var, r30 r30Var, j0c j0cVar, Object obj) {
        this.c = sr4Var;
        this.d = sr4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = j0cVar;
        this.h = obj;
    }

    public mj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
