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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bh2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public bh2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(z89 z89Var, boolean z) {
        RecyclerView.p(z89Var);
        if (z89Var.e(TLObject.FLAG_14)) {
            z89Var.p(0, TLObject.FLAG_14);
            eqf.l(z89Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            d89 d89Var = recyclerView.x;
            if (d89Var != null) {
                d89Var.A(z89Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.Q(z89Var);
            }
        }
        z89Var.t = null;
        r89 r89Var = (r89) this.g;
        if (r89Var == null) {
            r89Var = new r89();
            this.g = r89Var;
        }
        int i = z89Var.f;
        ArrayList arrayList = r89Var.b(i).a;
        if (((q89) r89Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        z89Var.o();
        arrayList.add(z89Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        w89 w89Var = recyclerView.y0;
        if (i >= 0 && i < w89Var.b()) {
            return !w89Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = dja.m(i, "invalid position ", ". State item count is ");
        m.append(w89Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final bh2 c(n20 n20Var) {
        return new bh2((wo4) this.c, (wo4) this.d, this.a, this.b, n20Var, (f40) this.f, (dze) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((wo4) this.c).t, "audio/raw");
    }

    public final void e(d89 d89Var, d89 d89Var2) {
        ((ArrayList) this.c).clear();
        f();
        r89 r89Var = (r89) this.g;
        if (r89Var == null) {
            r89Var = new r89();
            this.g = r89Var;
        }
        if (d89Var != null) {
            r89Var.b--;
        }
        if (r89Var.b == 0) {
            r89Var.a();
        }
        if (d89Var2 != null) {
            r89Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        ep epVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = epVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        epVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((z89) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        z89 X = RecyclerView.X(view);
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
    public final void i(z89 z89Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ep epVar = recyclerView.x0;
        boolean k = z89Var.k();
        View view = z89Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(z89Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (z89Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + z89Var + recyclerView.F());
        }
        if (z89Var.r()) {
            ld6.l("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((z89Var.l & 16) == 0) {
            WeakHashMap weakHashMap = eqf.a;
            if (view.hasTransientState()) {
                z = true;
                if (z89Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || z89Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = z89Var.c;
                            if (epVar.b != null) {
                                int i2 = epVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (epVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((z89) arrayList.get(i4)).c;
                                if (epVar.b == null) {
                                    break;
                                }
                                int i6 = epVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (epVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, z89Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(z89Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.Q(z89Var);
                if (r5 && !z3 && z) {
                    z89Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (z89Var.i()) {
        }
        recyclerView.f.Q(z89Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        i89 i89Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        z89 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (i89Var = recyclerView.g0) != null && !i89Var.c(X, X.d())) {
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
            ld6.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final z89 k(int i, long j) {
        z89 z89Var;
        int i2;
        int i3;
        z89 z89Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        l89 l89Var;
        z89 z89Var3;
        View view;
        z89 z89Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        w89 w89Var = recyclerView.y0;
        if (i < 0 || i >= w89Var.b()) {
            StringBuilder p = sr2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(w89Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (w89Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        z89Var2 = (z89) ((ArrayList) this.d).get(i7);
                        if (!z89Var2.s() && z89Var2.c() == i) {
                            z89Var2.a(32);
                            z89Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            z89 z89Var5 = (z89) ((ArrayList) this.d).get(i8);
                            if (!z89Var5.s()) {
                                z89Var = null;
                                i2 = 1;
                                if (z89Var5.e == c) {
                                    z89Var5.a(32);
                                    z89Var2 = z89Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            z89Var = null;
            i2 = 1;
            z89Var2 = null;
            i3 = z89Var2 != null ? i2 : 0;
        } else {
            z89Var = null;
            i2 = 1;
            i3 = 0;
            z89Var2 = null;
        }
        if (z89Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                z89Var4 = (z89) arrayList.get(i9);
                if (!z89Var4.s() && z89Var4.c() == i && !z89Var4.h() && (w89Var.g || !z89Var4.j())) {
                    z89Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = z89Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                z89 X = RecyclerView.X(view);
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
                        z89Var4 = z89Var;
                        break;
                    }
                    z89Var4 = (z89) arrayList2.get(i11);
                    if (!z89Var4.h() && z89Var4.c() == i && !z89Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                z89 X2 = RecyclerView.X(view);
                yy6 yy6Var = recyclerView.e;
                mg2 mg2Var = (mg2) yy6Var.c;
                int indexOfChild = ((RecyclerView) ((dk8) yy6Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ld6.i(view, "view is not a child, cannot hide ");
                    return z89Var;
                }
                if (!mg2Var.C(indexOfChild)) {
                    o7f.f(view, "trying to unhide a view that was not hidden");
                    return z89Var;
                }
                mg2Var.a(indexOfChild);
                yy6Var.y0(view);
                yy6 yy6Var2 = recyclerView.e;
                mg2 mg2Var2 = (mg2) yy6Var2.c;
                int indexOfChild2 = ((RecyclerView) ((dk8) yy6Var2.b).b).indexOfChild(view);
                int x = (indexOfChild2 == -1 || mg2Var2.C(indexOfChild2)) ? -1 : indexOfChild2 - mg2Var2.x(indexOfChild2);
                if (x == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    o7f.h(sb, recyclerView.F());
                    return z89Var;
                }
                recyclerView.e.A(x);
                j(view);
                X2.a(8224);
                z89Var4 = X2;
            }
            if (z89Var4 != null) {
                if (z89Var4.j()) {
                    i6 = w89Var.g;
                } else {
                    int i12 = z89Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + z89Var4 + recyclerView.F());
                    }
                    if (w89Var.g || recyclerView.x.d(z89Var4.c) == z89Var4.f) {
                        d89 d89Var = recyclerView.x;
                        if (!d89Var.b || z89Var4.e == d89Var.c(z89Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    z89Var4.a(4);
                    if (z89Var4.k()) {
                        recyclerView.removeDetachedView(z89Var4.a, false);
                        z89Var4.p.l(z89Var4);
                    } else if (z89Var4.s()) {
                        z89Var4.l &= -33;
                    }
                    i(z89Var4);
                    z89Var2 = z89Var;
                } else {
                    z89Var2 = z89Var4;
                    i3 = i2;
                }
            } else {
                z89Var2 = z89Var4;
            }
        }
        if (z89Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = sr2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(w89Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            d89 d89Var2 = recyclerView.x;
            if (d89Var2.b) {
                long c2 = d89Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        z89 z89Var6 = (z89) arrayList.get(size5);
                        long j3 = z89Var6.e;
                        View view2 = z89Var6.a;
                        if (j3 == c2 && !z89Var6.s()) {
                            if (d == z89Var6.f) {
                                z89Var6.a(32);
                                if (z89Var6.j() && !w89Var.g) {
                                    z89Var6.p(2, 14);
                                }
                                z89Var2 = z89Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                z89 X3 = RecyclerView.X(view2);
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
                            z89 z89Var7 = (z89) arrayList2.get(size6);
                            if (z89Var7.e != c2 || z89Var7.f()) {
                                size6--;
                            } else if (d == z89Var7.f) {
                                arrayList2.remove(size6);
                                z89Var2 = z89Var7;
                            } else {
                                g(size6);
                            }
                        }
                        z89Var2 = null;
                    }
                }
                if (z89Var2 != null) {
                    z89Var2.c = f2;
                    i3 = i2;
                }
            }
            if (z89Var2 == null) {
                r89 r89Var = (r89) this.g;
                if (r89Var == null) {
                    r89Var = new r89();
                    this.g = r89Var;
                }
                q89 q89Var = (q89) r89Var.a.get(d);
                if (q89Var != null) {
                    ArrayList arrayList5 = q89Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((z89) arrayList5.get(size7)).f()) {
                                z89Var3 = (z89) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                z89Var3 = null;
                if (z89Var3 != null) {
                    z89Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                z89Var2 = z89Var3;
            }
            if (z89Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((r89) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                z89Var = null;
                z89Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(z89Var2.a);
                if (M != null) {
                    z89Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                q89 b = ((r89) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                z89Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = z89Var2.a;
        if (i3 != 0 && !w89Var.g && z89Var2.e(TLObject.FLAG_13)) {
            z89Var2.p(0, TLObject.FLAG_13);
            if (w89Var.j) {
                recyclerView.t0(z89Var2, recyclerView.g0.l(w89Var, z89Var2, i89.b(z89Var2) | TLObject.FLAG_12, z89Var2.d()));
            }
        }
        if (w89Var.g && z89Var2.g()) {
            z89Var2.g = i;
        } else if (!z89Var2.g() || (z89Var2.l & 2) != 0 || z89Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            z89Var2.t = recyclerView;
            int i13 = z89Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((r89) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        l89Var = (l89) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(l89Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        l89Var = (l89) layoutParams;
                    } else {
                        l89Var = (l89) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(l89Var);
                    }
                    l89Var.a = z89Var2;
                    l89Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return z89Var2;
                }
            }
            d89 d89Var3 = recyclerView.x;
            d89Var3.getClass();
            z89Var2.c = f3;
            if (d89Var3.b) {
                z89Var2.e = d89Var3.c(f3);
            }
            z89Var2.p(i2, 519);
            int i14 = e8f.a;
            Trace.beginSection("RV OnBindView");
            d89Var3.w(z89Var2, f3, z89Var2.d());
            ArrayList arrayList6 = z89Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            z89Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof l89) {
                ((l89) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            q89 b2 = ((r89) this.g).b(z89Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = eqf.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = eqf.e(view3);
                Object t4Var = e == null ? z89Var : e instanceof s4 ? ((s4) e).a : new t4(e);
                if (t4Var == null || t4Var.getClass().equals(t4.class)) {
                    z89Var2.a(TLObject.FLAG_14);
                    eqf.l(view3, recyclerView.F0.e);
                }
            }
            if (w89Var.g) {
                z89Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            l89Var.a = z89Var2;
            l89Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return z89Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        l89Var.a = z89Var2;
        l89Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return z89Var2;
    }

    public final void l(z89 z89Var) {
        if (z89Var.q) {
            ((ArrayList) this.d).remove(z89Var);
        } else {
            ((ArrayList) this.c).remove(z89Var);
        }
        z89Var.p = null;
        z89Var.q = false;
        z89Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        k89 k89Var = ((RecyclerView) this.h).y;
        this.b = this.a + (k89Var != null ? k89Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public bh2(wo4 wo4Var, wo4 wo4Var2, int i, int i2, n20 n20Var, f40 f40Var, dze dzeVar, Object obj) {
        this.c = wo4Var;
        this.d = wo4Var2;
        this.a = i;
        this.b = i2;
        this.e = n20Var;
        this.f = f40Var;
        this.g = dzeVar;
        this.h = obj;
    }

    public bh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
