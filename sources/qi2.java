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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qi2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public qi2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(zc9 zc9Var, boolean z) {
        RecyclerView.n(zc9Var);
        if (zc9Var.e(TLObject.FLAG_14)) {
            zc9Var.p(0, TLObject.FLAG_14);
            pmc.l(zc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            cc9 cc9Var = recyclerView.x;
            if (cc9Var != null) {
                cc9Var.A(zc9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(zc9Var);
            }
        }
        zc9Var.t = null;
        rc9 rc9Var = (rc9) this.g;
        if (rc9Var == null) {
            rc9Var = new rc9();
            this.g = rc9Var;
        }
        int i = zc9Var.f;
        ArrayList arrayList = rc9Var.b(i).a;
        if (((qc9) rc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        zc9Var.o();
        arrayList.add(zc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        wc9 wc9Var = recyclerView.v0;
        if (i >= 0 && i < wc9Var.b()) {
            return !wc9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = nm9.l(i, "invalid position ", ". State item count is ");
        l.append(wc9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final qi2 c(c10 c10Var) {
        return new qi2((jq4) this.c, (jq4) this.d, this.a, this.b, c10Var, (u20) this.f, (exb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((jq4) this.c).t, "audio/raw");
    }

    public final void e(cc9 cc9Var, cc9 cc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        rc9 rc9Var = (rc9) this.g;
        if (rc9Var == null) {
            rc9Var = new rc9();
            this.g = rc9Var;
        }
        if (cc9Var != null) {
            rc9Var.b--;
        }
        if (rc9Var.b == 0) {
            rc9Var.a();
        }
        if (cc9Var2 != null) {
            rc9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        on onVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = onVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        onVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((zc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zc9 V = RecyclerView.V(view);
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
    public final void i(zc9 zc9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        on onVar = recyclerView.u0;
        boolean k = zc9Var.k();
        View view = zc9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(zc9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (zc9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + zc9Var + recyclerView.D());
        }
        if (zc9Var.r()) {
            te6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((zc9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = pmc.a;
            if (view.hasTransientState()) {
                z = true;
                if (zc9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || zc9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = zc9Var.c;
                            if (onVar.b != null) {
                                int i2 = onVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (onVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((zc9) arrayList.get(i4)).c;
                                if (onVar.b == null) {
                                    break;
                                }
                                int i6 = onVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (onVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, zc9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(zc9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.p(zc9Var);
                if (r5 && !z3 && z) {
                    zc9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (zc9Var.i()) {
        }
        recyclerView.f.p(zc9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        hc9 hc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zc9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (hc9Var = recyclerView.d0) != null && !hc9Var.c(V, V.d())) {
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
            te6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final zc9 k(int i, long j) {
        zc9 zc9Var;
        int i2;
        int i3;
        zc9 zc9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        lc9 lc9Var;
        zc9 zc9Var3;
        View view;
        zc9 zc9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        wc9 wc9Var = recyclerView.v0;
        if (i < 0 || i >= wc9Var.b()) {
            StringBuilder o = et2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(wc9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (wc9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        zc9Var2 = (zc9) ((ArrayList) this.d).get(i7);
                        if (!zc9Var2.s() && zc9Var2.c() == i) {
                            zc9Var2.a(32);
                            zc9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            zc9 zc9Var5 = (zc9) ((ArrayList) this.d).get(i8);
                            if (!zc9Var5.s()) {
                                zc9Var = null;
                                i2 = 1;
                                if (zc9Var5.e == c) {
                                    zc9Var5.a(32);
                                    zc9Var2 = zc9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            zc9Var = null;
            i2 = 1;
            zc9Var2 = null;
            i3 = zc9Var2 != null ? i2 : 0;
        } else {
            zc9Var = null;
            i2 = 1;
            i3 = 0;
            zc9Var2 = null;
        }
        if (zc9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                zc9Var4 = (zc9) arrayList.get(i9);
                if (!zc9Var4.s() && zc9Var4.c() == i && !zc9Var4.h() && (wc9Var.g || !zc9Var4.j())) {
                    zc9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = zc9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                zc9 V = RecyclerView.V(view);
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
                        zc9Var4 = zc9Var;
                        break;
                    }
                    zc9Var4 = (zc9) arrayList2.get(i11);
                    if (!zc9Var4.h() && zc9Var4.c() == i && !zc9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                zc9 V2 = RecyclerView.V(view);
                u07 u07Var = recyclerView.e;
                bi2 bi2Var = (bi2) u07Var.c;
                int indexOfChild = ((RecyclerView) ((bc9) u07Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    te6.h(view, "view is not a child, cannot hide ");
                    return zc9Var;
                }
                if (!bi2Var.w(indexOfChild)) {
                    rmb.f(view, "trying to unhide a view that was not hidden");
                    return zc9Var;
                }
                bi2Var.a(indexOfChild);
                u07Var.C0(view);
                u07 u07Var2 = recyclerView.e;
                bi2 bi2Var2 = (bi2) u07Var2.c;
                int indexOfChild2 = ((RecyclerView) ((bc9) u07Var2.b).b).indexOfChild(view);
                int q = (indexOfChild2 == -1 || bi2Var2.w(indexOfChild2)) ? -1 : indexOfChild2 - bi2Var2.q(indexOfChild2);
                if (q == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    nic.h(sb, recyclerView.D());
                    return zc9Var;
                }
                recyclerView.e.B(q);
                j(view);
                V2.a(8224);
                zc9Var4 = V2;
            }
            if (zc9Var4 != null) {
                if (zc9Var4.j()) {
                    i6 = wc9Var.g;
                } else {
                    int i12 = zc9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + zc9Var4 + recyclerView.D());
                    }
                    if (wc9Var.g || recyclerView.x.d(zc9Var4.c) == zc9Var4.f) {
                        cc9 cc9Var = recyclerView.x;
                        if (!cc9Var.b || zc9Var4.e == cc9Var.c(zc9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    zc9Var4.a(4);
                    if (zc9Var4.k()) {
                        recyclerView.removeDetachedView(zc9Var4.a, false);
                        zc9Var4.p.l(zc9Var4);
                    } else if (zc9Var4.s()) {
                        zc9Var4.l &= -33;
                    }
                    i(zc9Var4);
                    zc9Var2 = zc9Var;
                } else {
                    zc9Var2 = zc9Var4;
                    i3 = i2;
                }
            } else {
                zc9Var2 = zc9Var4;
            }
        }
        if (zc9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = et2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(wc9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            cc9 cc9Var2 = recyclerView.x;
            if (cc9Var2.b) {
                long c2 = cc9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        zc9 zc9Var6 = (zc9) arrayList.get(size5);
                        long j3 = zc9Var6.e;
                        View view2 = zc9Var6.a;
                        if (j3 == c2 && !zc9Var6.s()) {
                            if (d == zc9Var6.f) {
                                zc9Var6.a(32);
                                if (zc9Var6.j() && !wc9Var.g) {
                                    zc9Var6.p(2, 14);
                                }
                                zc9Var2 = zc9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                zc9 V3 = RecyclerView.V(view2);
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
                            zc9 zc9Var7 = (zc9) arrayList2.get(size6);
                            if (zc9Var7.e != c2 || zc9Var7.f()) {
                                size6--;
                            } else if (d == zc9Var7.f) {
                                arrayList2.remove(size6);
                                zc9Var2 = zc9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        zc9Var2 = null;
                    }
                }
                if (zc9Var2 != null) {
                    zc9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (zc9Var2 == null) {
                rc9 rc9Var = (rc9) this.g;
                if (rc9Var == null) {
                    rc9Var = new rc9();
                    this.g = rc9Var;
                }
                qc9 qc9Var = (qc9) rc9Var.a.get(d);
                if (qc9Var != null) {
                    ArrayList arrayList5 = qc9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((zc9) arrayList5.get(size7)).f()) {
                                zc9Var3 = (zc9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                zc9Var3 = null;
                if (zc9Var3 != null) {
                    zc9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                zc9Var2 = zc9Var3;
            }
            if (zc9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((rc9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                zc9Var = null;
                zc9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(zc9Var2.a);
                if (K != null) {
                    zc9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                qc9 b = ((rc9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                zc9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = zc9Var2.a;
        if (i3 != 0 && !wc9Var.g && zc9Var2.e(TLObject.FLAG_13)) {
            zc9Var2.p(0, TLObject.FLAG_13);
            if (wc9Var.j) {
                recyclerView.r0(zc9Var2, recyclerView.d0.l(wc9Var, zc9Var2, hc9.b(zc9Var2) | TLObject.FLAG_12, zc9Var2.d()));
            }
        }
        if (wc9Var.g && zc9Var2.g()) {
            zc9Var2.g = i;
        } else if (!zc9Var2.g() || (zc9Var2.l & 2) != 0 || zc9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            zc9Var2.t = recyclerView;
            int i13 = zc9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((rc9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        lc9Var = (lc9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(lc9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        lc9Var = (lc9) layoutParams;
                    } else {
                        lc9Var = (lc9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(lc9Var);
                    }
                    lc9Var.a = zc9Var2;
                    lc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return zc9Var2;
                }
            }
            cc9 cc9Var3 = recyclerView.x;
            cc9Var3.getClass();
            zc9Var2.c = f3;
            if (cc9Var3.b) {
                zc9Var2.e = cc9Var3.c(f3);
            }
            zc9Var2.p(i2, 519);
            int i14 = s6c.a;
            Trace.beginSection("RV OnBindView");
            cc9Var3.v(zc9Var2, f3, zc9Var2.d());
            ArrayList arrayList6 = zc9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            zc9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof lc9) {
                ((lc9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            qc9 b2 = ((rc9) this.g).b(zc9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = pmc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = pmc.e(view3);
                Object r4Var = e == null ? zc9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    zc9Var2.a(TLObject.FLAG_14);
                    pmc.l(view3, recyclerView.C0.e);
                }
            }
            if (wc9Var.g) {
                zc9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            lc9Var.a = zc9Var2;
            lc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return zc9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        lc9Var.a = zc9Var2;
        lc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return zc9Var2;
    }

    public final void l(zc9 zc9Var) {
        if (zc9Var.q) {
            ((ArrayList) this.d).remove(zc9Var);
        } else {
            ((ArrayList) this.c).remove(zc9Var);
        }
        zc9Var.p = null;
        zc9Var.q = false;
        zc9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        kc9 kc9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (kc9Var != null ? kc9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public qi2(jq4 jq4Var, jq4 jq4Var2, int i, int i2, c10 c10Var, u20 u20Var, exb exbVar, Object obj) {
        this.c = jq4Var;
        this.d = jq4Var2;
        this.a = i;
        this.b = i2;
        this.e = c10Var;
        this.f = u20Var;
        this.g = exbVar;
        this.h = obj;
    }

    public qi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
