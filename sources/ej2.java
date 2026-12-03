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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ej2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ej2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(pd9 pd9Var, boolean z) {
        RecyclerView.n(pd9Var);
        if (pd9Var.e(TLObject.FLAG_14)) {
            pd9Var.p(0, TLObject.FLAG_14);
            knc.l(pd9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            sc9 sc9Var = recyclerView.x;
            if (sc9Var != null) {
                sc9Var.A(pd9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(pd9Var);
            }
        }
        pd9Var.t = null;
        hd9 hd9Var = (hd9) this.g;
        if (hd9Var == null) {
            hd9Var = new hd9();
            this.g = hd9Var;
        }
        int i = pd9Var.f;
        ArrayList arrayList = hd9Var.b(i).a;
        if (((gd9) hd9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        pd9Var.o();
        arrayList.add(pd9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        md9 md9Var = recyclerView.v0;
        if (i >= 0 && i < md9Var.b()) {
            return !md9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = ep9.l(i, "invalid position ", ". State item count is ");
        l.append(md9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final ej2 c(q10 q10Var) {
        return new ej2((er4) this.c, (er4) this.d, this.a, this.b, q10Var, (i30) this.f, (wxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((er4) this.c).t, "audio/raw");
    }

    public final void e(sc9 sc9Var, sc9 sc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        hd9 hd9Var = (hd9) this.g;
        if (hd9Var == null) {
            hd9Var = new hd9();
            this.g = hd9Var;
        }
        if (sc9Var != null) {
            hd9Var.b--;
        }
        if (hd9Var.b == 0) {
            hd9Var.a();
        }
        if (sc9Var2 != null) {
            hd9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        co coVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = coVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        coVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((pd9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        pd9 V = RecyclerView.V(view);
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
    public final void i(pd9 pd9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        co coVar = recyclerView.u0;
        boolean k = pd9Var.k();
        View view = pd9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(pd9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (pd9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + pd9Var + recyclerView.D());
        }
        if (pd9Var.r()) {
            pf6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((pd9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = knc.a;
            if (view.hasTransientState()) {
                z = true;
                if (pd9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || pd9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = pd9Var.c;
                            if (coVar.b != null) {
                                int i2 = coVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (coVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((pd9) arrayList.get(i4)).c;
                                if (coVar.b == null) {
                                    break;
                                }
                                int i6 = coVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (coVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, pd9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(pd9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.r(pd9Var);
                if (r5 && !z3 && z) {
                    pd9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (pd9Var.i()) {
        }
        recyclerView.f.r(pd9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        xc9 xc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pd9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (xc9Var = recyclerView.d0) != null && !xc9Var.c(V, V.d())) {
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
            pf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final pd9 k(int i, long j) {
        pd9 pd9Var;
        int i2;
        int i3;
        pd9 pd9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        bd9 bd9Var;
        pd9 pd9Var3;
        View view;
        pd9 pd9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        md9 md9Var = recyclerView.v0;
        if (i < 0 || i >= md9Var.b()) {
            StringBuilder o = zt2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(md9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (md9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        pd9Var2 = (pd9) ((ArrayList) this.d).get(i7);
                        if (!pd9Var2.s() && pd9Var2.c() == i) {
                            pd9Var2.a(32);
                            pd9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            pd9 pd9Var5 = (pd9) ((ArrayList) this.d).get(i8);
                            if (!pd9Var5.s()) {
                                pd9Var = null;
                                i2 = 1;
                                if (pd9Var5.e == c) {
                                    pd9Var5.a(32);
                                    pd9Var2 = pd9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            pd9Var = null;
            i2 = 1;
            pd9Var2 = null;
            i3 = pd9Var2 != null ? i2 : 0;
        } else {
            pd9Var = null;
            i2 = 1;
            i3 = 0;
            pd9Var2 = null;
        }
        if (pd9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                pd9Var4 = (pd9) arrayList.get(i9);
                if (!pd9Var4.s() && pd9Var4.c() == i && !pd9Var4.h() && (md9Var.g || !pd9Var4.j())) {
                    pd9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = pd9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                pd9 V = RecyclerView.V(view);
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
                        pd9Var4 = pd9Var;
                        break;
                    }
                    pd9Var4 = (pd9) arrayList2.get(i11);
                    if (!pd9Var4.h() && pd9Var4.c() == i && !pd9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                pd9 V2 = RecyclerView.V(view);
                p17 p17Var = recyclerView.e;
                pi2 pi2Var = (pi2) p17Var.c;
                int indexOfChild = ((RecyclerView) ((gw8) p17Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    pf6.h(view, "view is not a child, cannot hide ");
                    return pd9Var;
                }
                if (!pi2Var.y(indexOfChild)) {
                    knb.f(view, "trying to unhide a view that was not hidden");
                    return pd9Var;
                }
                pi2Var.a(indexOfChild);
                p17Var.C0(view);
                p17 p17Var2 = recyclerView.e;
                pi2 pi2Var2 = (pi2) p17Var2.c;
                int indexOfChild2 = ((RecyclerView) ((gw8) p17Var2.b).b).indexOfChild(view);
                int t = (indexOfChild2 == -1 || pi2Var2.y(indexOfChild2)) ? -1 : indexOfChild2 - pi2Var2.t(indexOfChild2);
                if (t == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    rkc.g(sb, recyclerView.D());
                    return pd9Var;
                }
                recyclerView.e.B(t);
                j(view);
                V2.a(8224);
                pd9Var4 = V2;
            }
            if (pd9Var4 != null) {
                if (pd9Var4.j()) {
                    i6 = md9Var.g;
                } else {
                    int i12 = pd9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + pd9Var4 + recyclerView.D());
                    }
                    if (md9Var.g || recyclerView.x.d(pd9Var4.c) == pd9Var4.f) {
                        sc9 sc9Var = recyclerView.x;
                        if (!sc9Var.b || pd9Var4.e == sc9Var.c(pd9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    pd9Var4.a(4);
                    if (pd9Var4.k()) {
                        recyclerView.removeDetachedView(pd9Var4.a, false);
                        pd9Var4.p.l(pd9Var4);
                    } else if (pd9Var4.s()) {
                        pd9Var4.l &= -33;
                    }
                    i(pd9Var4);
                    pd9Var2 = pd9Var;
                } else {
                    pd9Var2 = pd9Var4;
                    i3 = i2;
                }
            } else {
                pd9Var2 = pd9Var4;
            }
        }
        if (pd9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = zt2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(md9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            sc9 sc9Var2 = recyclerView.x;
            if (sc9Var2.b) {
                long c2 = sc9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        pd9 pd9Var6 = (pd9) arrayList.get(size5);
                        long j3 = pd9Var6.e;
                        View view2 = pd9Var6.a;
                        if (j3 == c2 && !pd9Var6.s()) {
                            if (d == pd9Var6.f) {
                                pd9Var6.a(32);
                                if (pd9Var6.j() && !md9Var.g) {
                                    pd9Var6.p(2, 14);
                                }
                                pd9Var2 = pd9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                pd9 V3 = RecyclerView.V(view2);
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
                            pd9 pd9Var7 = (pd9) arrayList2.get(size6);
                            if (pd9Var7.e != c2 || pd9Var7.f()) {
                                size6--;
                            } else if (d == pd9Var7.f) {
                                arrayList2.remove(size6);
                                pd9Var2 = pd9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        pd9Var2 = null;
                    }
                }
                if (pd9Var2 != null) {
                    pd9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (pd9Var2 == null) {
                hd9 hd9Var = (hd9) this.g;
                if (hd9Var == null) {
                    hd9Var = new hd9();
                    this.g = hd9Var;
                }
                gd9 gd9Var = (gd9) hd9Var.a.get(d);
                if (gd9Var != null) {
                    ArrayList arrayList5 = gd9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((pd9) arrayList5.get(size7)).f()) {
                                pd9Var3 = (pd9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                pd9Var3 = null;
                if (pd9Var3 != null) {
                    pd9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                pd9Var2 = pd9Var3;
            }
            if (pd9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((hd9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                pd9Var = null;
                pd9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(pd9Var2.a);
                if (K != null) {
                    pd9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                gd9 b = ((hd9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                pd9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = pd9Var2.a;
        if (i3 != 0 && !md9Var.g && pd9Var2.e(TLObject.FLAG_13)) {
            pd9Var2.p(0, TLObject.FLAG_13);
            if (md9Var.j) {
                recyclerView.r0(pd9Var2, recyclerView.d0.l(md9Var, pd9Var2, xc9.b(pd9Var2) | TLObject.FLAG_12, pd9Var2.d()));
            }
        }
        if (md9Var.g && pd9Var2.g()) {
            pd9Var2.g = i;
        } else if (!pd9Var2.g() || (pd9Var2.l & 2) != 0 || pd9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            pd9Var2.t = recyclerView;
            int i13 = pd9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((hd9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        bd9Var = (bd9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(bd9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        bd9Var = (bd9) layoutParams;
                    } else {
                        bd9Var = (bd9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(bd9Var);
                    }
                    bd9Var.a = pd9Var2;
                    bd9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return pd9Var2;
                }
            }
            sc9 sc9Var3 = recyclerView.x;
            sc9Var3.getClass();
            pd9Var2.c = f3;
            if (sc9Var3.b) {
                pd9Var2.e = sc9Var3.c(f3);
            }
            pd9Var2.p(i2, 519);
            int i14 = l7c.a;
            Trace.beginSection("RV OnBindView");
            sc9Var3.w(pd9Var2, f3, pd9Var2.d());
            ArrayList arrayList6 = pd9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            pd9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof bd9) {
                ((bd9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            gd9 b2 = ((hd9) this.g).b(pd9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = knc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = knc.e(view3);
                Object r4Var = e == null ? pd9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    pd9Var2.a(TLObject.FLAG_14);
                    knc.l(view3, recyclerView.C0.e);
                }
            }
            if (md9Var.g) {
                pd9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            bd9Var.a = pd9Var2;
            bd9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return pd9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        bd9Var.a = pd9Var2;
        bd9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return pd9Var2;
    }

    public final void l(pd9 pd9Var) {
        if (pd9Var.q) {
            ((ArrayList) this.d).remove(pd9Var);
        } else {
            ((ArrayList) this.c).remove(pd9Var);
        }
        pd9Var.p = null;
        pd9Var.q = false;
        pd9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        ad9 ad9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (ad9Var != null ? ad9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ej2(er4 er4Var, er4 er4Var2, int i, int i2, q10 q10Var, i30 i30Var, wxb wxbVar, Object obj) {
        this.c = er4Var;
        this.d = er4Var2;
        this.a = i;
        this.b = i2;
        this.e = q10Var;
        this.f = i30Var;
        this.g = wxbVar;
        this.h = obj;
    }

    public ej2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
