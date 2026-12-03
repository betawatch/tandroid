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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public dj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(od9 od9Var, boolean z) {
        RecyclerView.n(od9Var);
        if (od9Var.e(TLObject.FLAG_14)) {
            od9Var.p(0, TLObject.FLAG_14);
            jnc.l(od9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            rc9 rc9Var = recyclerView.x;
            if (rc9Var != null) {
                rc9Var.A(od9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(od9Var);
            }
        }
        od9Var.t = null;
        gd9 gd9Var = (gd9) this.g;
        if (gd9Var == null) {
            gd9Var = new gd9();
            this.g = gd9Var;
        }
        int i = od9Var.f;
        ArrayList arrayList = gd9Var.b(i).a;
        if (((fd9) gd9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        od9Var.o();
        arrayList.add(od9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ld9 ld9Var = recyclerView.v0;
        if (i >= 0 && i < ld9Var.b()) {
            return !ld9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = cn9.m(i, "invalid position ", ". State item count is ");
        m.append(ld9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final dj2 c(p10 p10Var) {
        return new dj2((cr4) this.c, (cr4) this.d, this.a, this.b, p10Var, (h30) this.f, (wxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((cr4) this.c).t, "audio/raw");
    }

    public final void e(rc9 rc9Var, rc9 rc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        gd9 gd9Var = (gd9) this.g;
        if (gd9Var == null) {
            gd9Var = new gd9();
            this.g = gd9Var;
        }
        if (rc9Var != null) {
            gd9Var.b--;
        }
        if (gd9Var.b == 0) {
            gd9Var.a();
        }
        if (rc9Var2 != null) {
            gd9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        bo boVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = boVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        boVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((od9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        od9 V = RecyclerView.V(view);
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
    public final void i(od9 od9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        bo boVar = recyclerView.u0;
        boolean k = od9Var.k();
        View view = od9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(od9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (od9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + od9Var + recyclerView.D());
        }
        if (od9Var.r()) {
            nf6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((od9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = jnc.a;
            if (view.hasTransientState()) {
                z = true;
                if (od9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || od9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = od9Var.c;
                            if (boVar.b != null) {
                                int i2 = boVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (boVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((od9) arrayList.get(i4)).c;
                                if (boVar.b == null) {
                                    break;
                                }
                                int i6 = boVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (boVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, od9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(od9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.r(od9Var);
                if (r5 && !z3 && z) {
                    od9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (od9Var.i()) {
        }
        recyclerView.f.r(od9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        wc9 wc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        od9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (wc9Var = recyclerView.d0) != null && !wc9Var.c(V, V.d())) {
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
            nf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final od9 k(int i, long j) {
        od9 od9Var;
        int i2;
        int i3;
        od9 od9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        ad9 ad9Var;
        od9 od9Var3;
        View view;
        od9 od9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ld9 ld9Var = recyclerView.v0;
        if (i < 0 || i >= ld9Var.b()) {
            StringBuilder p = wt2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(ld9Var.b());
            p.append(recyclerView.D());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (ld9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        od9Var2 = (od9) ((ArrayList) this.d).get(i7);
                        if (!od9Var2.s() && od9Var2.c() == i) {
                            od9Var2.a(32);
                            od9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            od9 od9Var5 = (od9) ((ArrayList) this.d).get(i8);
                            if (!od9Var5.s()) {
                                od9Var = null;
                                i2 = 1;
                                if (od9Var5.e == c) {
                                    od9Var5.a(32);
                                    od9Var2 = od9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            od9Var = null;
            i2 = 1;
            od9Var2 = null;
            i3 = od9Var2 != null ? i2 : 0;
        } else {
            od9Var = null;
            i2 = 1;
            i3 = 0;
            od9Var2 = null;
        }
        if (od9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                od9Var4 = (od9) arrayList.get(i9);
                if (!od9Var4.s() && od9Var4.c() == i && !od9Var4.h() && (ld9Var.g || !od9Var4.j())) {
                    od9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = od9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                od9 V = RecyclerView.V(view);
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
                        od9Var4 = od9Var;
                        break;
                    }
                    od9Var4 = (od9) arrayList2.get(i11);
                    if (!od9Var4.h() && od9Var4.c() == i && !od9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                od9 V2 = RecyclerView.V(view);
                n17 n17Var = recyclerView.e;
                oi2 oi2Var = (oi2) n17Var.c;
                int indexOfChild = ((RecyclerView) ((fw8) n17Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    nf6.h(view, "view is not a child, cannot hide ");
                    return od9Var;
                }
                if (!oi2Var.y(indexOfChild)) {
                    jnb.f(view, "trying to unhide a view that was not hidden");
                    return od9Var;
                }
                oi2Var.a(indexOfChild);
                n17Var.C0(view);
                n17 n17Var2 = recyclerView.e;
                oi2 oi2Var2 = (oi2) n17Var2.c;
                int indexOfChild2 = ((RecyclerView) ((fw8) n17Var2.b).b).indexOfChild(view);
                int t = (indexOfChild2 == -1 || oi2Var2.y(indexOfChild2)) ? -1 : indexOfChild2 - oi2Var2.t(indexOfChild2);
                if (t == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    qkc.g(sb, recyclerView.D());
                    return od9Var;
                }
                recyclerView.e.B(t);
                j(view);
                V2.a(8224);
                od9Var4 = V2;
            }
            if (od9Var4 != null) {
                if (od9Var4.j()) {
                    i6 = ld9Var.g;
                } else {
                    int i12 = od9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + od9Var4 + recyclerView.D());
                    }
                    if (ld9Var.g || recyclerView.x.d(od9Var4.c) == od9Var4.f) {
                        rc9 rc9Var = recyclerView.x;
                        if (!rc9Var.b || od9Var4.e == rc9Var.c(od9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    od9Var4.a(4);
                    if (od9Var4.k()) {
                        recyclerView.removeDetachedView(od9Var4.a, false);
                        od9Var4.p.l(od9Var4);
                    } else if (od9Var4.s()) {
                        od9Var4.l &= -33;
                    }
                    i(od9Var4);
                    od9Var2 = od9Var;
                } else {
                    od9Var2 = od9Var4;
                    i3 = i2;
                }
            } else {
                od9Var2 = od9Var4;
            }
        }
        if (od9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = wt2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(ld9Var.b());
                p2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            rc9 rc9Var2 = recyclerView.x;
            if (rc9Var2.b) {
                long c2 = rc9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        od9 od9Var6 = (od9) arrayList.get(size5);
                        long j3 = od9Var6.e;
                        View view2 = od9Var6.a;
                        if (j3 == c2 && !od9Var6.s()) {
                            if (d == od9Var6.f) {
                                od9Var6.a(32);
                                if (od9Var6.j() && !ld9Var.g) {
                                    od9Var6.p(2, 14);
                                }
                                od9Var2 = od9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                od9 V3 = RecyclerView.V(view2);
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
                            od9 od9Var7 = (od9) arrayList2.get(size6);
                            if (od9Var7.e != c2 || od9Var7.f()) {
                                size6--;
                            } else if (d == od9Var7.f) {
                                arrayList2.remove(size6);
                                od9Var2 = od9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        od9Var2 = null;
                    }
                }
                if (od9Var2 != null) {
                    od9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (od9Var2 == null) {
                gd9 gd9Var = (gd9) this.g;
                if (gd9Var == null) {
                    gd9Var = new gd9();
                    this.g = gd9Var;
                }
                fd9 fd9Var = (fd9) gd9Var.a.get(d);
                if (fd9Var != null) {
                    ArrayList arrayList5 = fd9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((od9) arrayList5.get(size7)).f()) {
                                od9Var3 = (od9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                od9Var3 = null;
                if (od9Var3 != null) {
                    od9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                od9Var2 = od9Var3;
            }
            if (od9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((gd9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                od9Var = null;
                od9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(od9Var2.a);
                if (K != null) {
                    od9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                fd9 b = ((gd9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                od9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = od9Var2.a;
        if (i3 != 0 && !ld9Var.g && od9Var2.e(TLObject.FLAG_13)) {
            od9Var2.p(0, TLObject.FLAG_13);
            if (ld9Var.j) {
                recyclerView.r0(od9Var2, recyclerView.d0.l(ld9Var, od9Var2, wc9.b(od9Var2) | TLObject.FLAG_12, od9Var2.d()));
            }
        }
        if (ld9Var.g && od9Var2.g()) {
            od9Var2.g = i;
        } else if (!od9Var2.g() || (od9Var2.l & 2) != 0 || od9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            od9Var2.t = recyclerView;
            int i13 = od9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((gd9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        ad9Var = (ad9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(ad9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        ad9Var = (ad9) layoutParams;
                    } else {
                        ad9Var = (ad9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(ad9Var);
                    }
                    ad9Var.a = od9Var2;
                    ad9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return od9Var2;
                }
            }
            rc9 rc9Var3 = recyclerView.x;
            rc9Var3.getClass();
            od9Var2.c = f3;
            if (rc9Var3.b) {
                od9Var2.e = rc9Var3.c(f3);
            }
            od9Var2.p(i2, 519);
            int i14 = k7c.a;
            Trace.beginSection("RV OnBindView");
            rc9Var3.w(od9Var2, f3, od9Var2.d());
            ArrayList arrayList6 = od9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            od9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof ad9) {
                ((ad9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            fd9 b2 = ((gd9) this.g).b(od9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = jnc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = jnc.e(view3);
                Object r4Var = e == null ? od9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    od9Var2.a(TLObject.FLAG_14);
                    jnc.l(view3, recyclerView.C0.e);
                }
            }
            if (ld9Var.g) {
                od9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            ad9Var.a = od9Var2;
            ad9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return od9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        ad9Var.a = od9Var2;
        ad9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return od9Var2;
    }

    public final void l(od9 od9Var) {
        if (od9Var.q) {
            ((ArrayList) this.d).remove(od9Var);
        } else {
            ((ArrayList) this.c).remove(od9Var);
        }
        od9Var.p = null;
        od9Var.q = false;
        od9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        zc9 zc9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (zc9Var != null ? zc9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public dj2(cr4 cr4Var, cr4 cr4Var2, int i, int i2, p10 p10Var, h30 h30Var, wxb wxbVar, Object obj) {
        this.c = cr4Var;
        this.d = cr4Var2;
        this.a = i;
        this.b = i2;
        this.e = p10Var;
        this.f = h30Var;
        this.g = wxbVar;
        this.h = obj;
    }

    public dj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
