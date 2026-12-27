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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ul2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ul2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(qo9 qo9Var, boolean z) {
        RecyclerView.p(qo9Var);
        if (qo9Var.e(TLObject.FLAG_14)) {
            qo9Var.p(0, TLObject.FLAG_14);
            dme.l(qo9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            un9 un9Var = recyclerView.x;
            if (un9Var != null) {
                un9Var.A(qo9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.B(qo9Var);
            }
        }
        qo9Var.t = null;
        io9 io9Var = (io9) this.g;
        if (io9Var == null) {
            io9Var = new io9();
            this.g = io9Var;
        }
        int i = qo9Var.f;
        ArrayList arrayList = io9Var.b(i).a;
        if (((ho9) io9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        qo9Var.o();
        arrayList.add(qo9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        no9 no9Var = recyclerView.y0;
        if (i >= 0 && i < no9Var.b()) {
            return !no9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = uwb.l(i, "invalid position ", ". State item count is ");
        l.append(no9Var.b());
        l.append(recyclerView.F());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final ul2 c(i30 i30Var) {
        return new ul2((bx4) this.c, (bx4) this.d, this.a, this.b, i30Var, (a50) this.f, (nud) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((bx4) this.c).t, "audio/raw");
    }

    public final void e(un9 un9Var, un9 un9Var2) {
        ((ArrayList) this.c).clear();
        f();
        io9 io9Var = (io9) this.g;
        if (io9Var == null) {
            io9Var = new io9();
            this.g = io9Var;
        }
        if (un9Var != null) {
            io9Var.b--;
        }
        if (io9Var.b == 0) {
            io9Var.a();
        }
        if (un9Var2 != null) {
            io9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        pp ppVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = ppVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        ppVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((qo9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.g0 == null || X.i()) {
            return;
        }
        recyclerView.g0.f(X);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(qo9 qo9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp ppVar = recyclerView.x0;
        boolean k = qo9Var.k();
        View view = qo9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(qo9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (qo9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + qo9Var + recyclerView.F());
        }
        if (qo9Var.r()) {
            no6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((qo9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = dme.a;
            if (view.hasTransientState()) {
                z = true;
                if (qo9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || qo9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = qo9Var.c;
                            if (ppVar.b != null) {
                                int i2 = ppVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (ppVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((qo9) arrayList.get(i4)).c;
                                if (ppVar.b == null) {
                                    break;
                                }
                                int i6 = ppVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (ppVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, qo9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(qo9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.B(qo9Var);
                if (r5 && !z3 && z) {
                    qo9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (qo9Var.i()) {
        }
        recyclerView.f.B(qo9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        zn9 zn9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (zn9Var = recyclerView.g0) != null && !zn9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
            return;
        }
        if (X.h() && !X.j() && !recyclerView.x.b) {
            no6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
            return;
        }
        X.p = this;
        X.q = false;
        ((ArrayList) this.c).add(X);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qo9 k(int i, long j) {
        qo9 qo9Var;
        int i2;
        int i3;
        qo9 qo9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        co9 co9Var;
        qo9 qo9Var3;
        View view;
        qo9 qo9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        no9 no9Var = recyclerView.y0;
        if (i < 0 || i >= no9Var.b()) {
            StringBuilder p = rw2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(no9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (no9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        qo9Var2 = (qo9) ((ArrayList) this.d).get(i7);
                        if (!qo9Var2.s() && qo9Var2.c() == i) {
                            qo9Var2.a(32);
                            qo9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            qo9 qo9Var5 = (qo9) ((ArrayList) this.d).get(i8);
                            if (!qo9Var5.s()) {
                                qo9Var = null;
                                i2 = 1;
                                if (qo9Var5.e == c) {
                                    qo9Var5.a(32);
                                    qo9Var2 = qo9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            qo9Var = null;
            i2 = 1;
            qo9Var2 = null;
            i3 = qo9Var2 != null ? i2 : 0;
        } else {
            qo9Var = null;
            i2 = 1;
            i3 = 0;
            qo9Var2 = null;
        }
        if (qo9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                qo9Var4 = (qo9) arrayList.get(i9);
                if (!qo9Var4.s() && qo9Var4.c() == i && !qo9Var4.h() && (no9Var.g || !qo9Var4.j())) {
                    qo9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = qo9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                qo9 X = RecyclerView.X(view);
                if (X.c() == i && !X.h() && !X.j()) {
                    break;
                }
                i10++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size4) {
                        qo9Var4 = qo9Var;
                        break;
                    }
                    qo9Var4 = (qo9) arrayList2.get(i11);
                    if (!qo9Var4.h() && qo9Var4.c() == i && !qo9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                qo9 X2 = RecyclerView.X(view);
                fa7 fa7Var = recyclerView.e;
                fl2 fl2Var = (fl2) fa7Var.c;
                int indexOfChild = ((RecyclerView) ((jc5) fa7Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    no6.i(view, "view is not a child, cannot hide ");
                    return qo9Var;
                }
                if (!fl2Var.F(indexOfChild)) {
                    mvd.g(view, "trying to unhide a view that was not hidden");
                    return qo9Var;
                }
                fl2Var.x(indexOfChild);
                fa7Var.F0(view);
                fa7 fa7Var2 = recyclerView.e;
                fl2 fl2Var2 = (fl2) fa7Var2.c;
                int indexOfChild2 = ((RecyclerView) ((jc5) fa7Var2.b).b).indexOfChild(view);
                int z2 = (indexOfChild2 == -1 || fl2Var2.F(indexOfChild2)) ? -1 : indexOfChild2 - fl2Var2.z(indexOfChild2);
                if (z2 == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    mvd.i(sb, recyclerView.F());
                    return qo9Var;
                }
                recyclerView.e.y(z2);
                j(view);
                X2.a(8224);
                qo9Var4 = X2;
            }
            if (qo9Var4 != null) {
                if (qo9Var4.j()) {
                    i6 = no9Var.g;
                } else {
                    int i12 = qo9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + qo9Var4 + recyclerView.F());
                    }
                    if (no9Var.g || recyclerView.x.d(qo9Var4.c) == qo9Var4.f) {
                        un9 un9Var = recyclerView.x;
                        if (!un9Var.b || qo9Var4.e == un9Var.c(qo9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    qo9Var4.a(4);
                    if (qo9Var4.k()) {
                        recyclerView.removeDetachedView(qo9Var4.a, false);
                        qo9Var4.p.l(qo9Var4);
                    } else if (qo9Var4.s()) {
                        qo9Var4.l &= -33;
                    }
                    i(qo9Var4);
                    qo9Var2 = qo9Var;
                } else {
                    qo9Var2 = qo9Var4;
                    i3 = i2;
                }
            } else {
                qo9Var2 = qo9Var4;
            }
        }
        if (qo9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = rw2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(no9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            un9 un9Var2 = recyclerView.x;
            if (un9Var2.b) {
                long c2 = un9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        qo9 qo9Var6 = (qo9) arrayList.get(size5);
                        long j3 = qo9Var6.e;
                        View view2 = qo9Var6.a;
                        if (j3 == c2 && !qo9Var6.s()) {
                            if (d == qo9Var6.f) {
                                qo9Var6.a(32);
                                if (qo9Var6.j() && !no9Var.g) {
                                    qo9Var6.p(2, 14);
                                }
                                qo9Var2 = qo9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                qo9 X3 = RecyclerView.X(view2);
                                X3.p = null;
                                X3.q = false;
                                X3.l &= -33;
                                i(X3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            qo9 qo9Var7 = (qo9) arrayList2.get(size6);
                            if (qo9Var7.e != c2 || qo9Var7.f()) {
                                size6--;
                            } else if (d == qo9Var7.f) {
                                arrayList2.remove(size6);
                                qo9Var2 = qo9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        qo9Var2 = null;
                    }
                }
                if (qo9Var2 != null) {
                    qo9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (qo9Var2 == null) {
                io9 io9Var = (io9) this.g;
                if (io9Var == null) {
                    io9Var = new io9();
                    this.g = io9Var;
                }
                ho9 ho9Var = (ho9) io9Var.a.get(d);
                if (ho9Var != null) {
                    ArrayList arrayList5 = ho9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((qo9) arrayList5.get(size7)).f()) {
                                qo9Var3 = (qo9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                qo9Var3 = null;
                if (qo9Var3 != null) {
                    qo9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                qo9Var2 = qo9Var3;
            }
            if (qo9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((io9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                qo9Var = null;
                qo9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(qo9Var2.a);
                if (M != null) {
                    qo9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                ho9 b = ((io9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                qo9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = qo9Var2.a;
        if (i3 != 0 && !no9Var.g && qo9Var2.e(TLObject.FLAG_13)) {
            qo9Var2.p(0, TLObject.FLAG_13);
            if (no9Var.j) {
                recyclerView.t0(qo9Var2, recyclerView.g0.l(no9Var, qo9Var2, zn9.b(qo9Var2) | TLObject.FLAG_12, qo9Var2.d()));
            }
        }
        if (no9Var.g && qo9Var2.g()) {
            qo9Var2.g = i;
        } else if (!qo9Var2.g() || (qo9Var2.l & 2) != 0 || qo9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            qo9Var2.t = recyclerView;
            int i13 = qo9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((io9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        co9Var = (co9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(co9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        co9Var = (co9) layoutParams;
                    } else {
                        co9Var = (co9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(co9Var);
                    }
                    co9Var.a = qo9Var2;
                    co9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return qo9Var2;
                }
            }
            un9 un9Var3 = recyclerView.x;
            un9Var3.getClass();
            qo9Var2.c = f3;
            if (un9Var3.b) {
                qo9Var2.e = un9Var3.c(f3);
            }
            qo9Var2.p(i2, 519);
            int i14 = b4e.a;
            Trace.beginSection("RV OnBindView");
            un9Var3.w(qo9Var2, f3, qo9Var2.d());
            ArrayList arrayList6 = qo9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            qo9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof co9) {
                ((co9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            ho9 b2 = ((io9) this.g).b(qo9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = dme.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = dme.e(view3);
                Object r4Var = e == null ? qo9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    qo9Var2.a(TLObject.FLAG_14);
                    dme.l(view3, recyclerView.F0.e);
                }
            }
            if (no9Var.g) {
                qo9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            co9Var.a = qo9Var2;
            co9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return qo9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        co9Var.a = qo9Var2;
        co9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return qo9Var2;
    }

    public final void l(qo9 qo9Var) {
        if (qo9Var.q) {
            ((ArrayList) this.d).remove(qo9Var);
        } else {
            ((ArrayList) this.c).remove(qo9Var);
        }
        qo9Var.p = null;
        qo9Var.q = false;
        qo9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        bo9 bo9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (bo9Var != null ? bo9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ul2(bx4 bx4Var, bx4 bx4Var2, int i, int i2, i30 i30Var, a50 a50Var, nud nudVar, Object obj) {
        this.c = bx4Var;
        this.d = bx4Var2;
        this.a = i;
        this.b = i2;
        this.e = i30Var;
        this.f = a50Var;
        this.g = nudVar;
        this.h = obj;
    }

    public ul2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
