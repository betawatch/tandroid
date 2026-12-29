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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public jj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(ci9 ci9Var, boolean z) {
        RecyclerView.p(ci9Var);
        if (ci9Var.e(TLObject.FLAG_14)) {
            ci9Var.p(0, TLObject.FLAG_14);
            cif.l(ci9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gh9 gh9Var = recyclerView.x;
            if (gh9Var != null) {
                gh9Var.A(ci9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.L0(ci9Var);
            }
        }
        ci9Var.t = null;
        uh9 uh9Var = (uh9) this.g;
        if (uh9Var == null) {
            uh9Var = new uh9();
            this.g = uh9Var;
        }
        int i = ci9Var.f;
        ArrayList arrayList = uh9Var.b(i).a;
        if (((th9) uh9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ci9Var.o();
        arrayList.add(ci9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zh9 zh9Var = recyclerView.y0;
        if (i >= 0 && i < zh9Var.b()) {
            return !zh9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = mob.m(i, "invalid position ", ". State item count is ");
        m.append(zh9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final jj2 c(t20 t20Var) {
        return new jj2((et4) this.c, (et4) this.d, this.a, this.b, t20Var, (l40) this.f, (dqe) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((et4) this.c).t, "audio/raw");
    }

    public final void e(gh9 gh9Var, gh9 gh9Var2) {
        ((ArrayList) this.c).clear();
        f();
        uh9 uh9Var = (uh9) this.g;
        if (uh9Var == null) {
            uh9Var = new uh9();
            this.g = uh9Var;
        }
        if (gh9Var != null) {
            uh9Var.b--;
        }
        if (uh9Var.b == 0) {
            uh9Var.a();
        }
        if (gh9Var2 != null) {
            uh9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        cp cpVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = cpVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        cpVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ci9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ci9 X = RecyclerView.X(view);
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
    public final void i(ci9 ci9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        cp cpVar = recyclerView.x0;
        boolean k = ci9Var.k();
        View view = ci9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ci9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ci9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ci9Var + recyclerView.F());
        }
        if (ci9Var.r()) {
            ej6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((ci9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = cif.a;
            if (view.hasTransientState()) {
                z = true;
                if (ci9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || ci9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = ci9Var.c;
                            if (cpVar.b != null) {
                                int i2 = cpVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (cpVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((ci9) arrayList.get(i4)).c;
                                if (cpVar.b == null) {
                                    break;
                                }
                                int i6 = cpVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (cpVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, ci9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(ci9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.L0(ci9Var);
                if (r5 && !z3 && z) {
                    ci9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (ci9Var.i()) {
        }
        recyclerView.f.L0(ci9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        lh9 lh9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ci9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (lh9Var = recyclerView.g0) != null && !lh9Var.c(X, X.d())) {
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
            ej6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final ci9 k(int i, long j) {
        ci9 ci9Var;
        int i2;
        int i3;
        ci9 ci9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        oh9 oh9Var;
        ci9 ci9Var3;
        View view;
        ci9 ci9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zh9 zh9Var = recyclerView.y0;
        if (i < 0 || i >= zh9Var.b()) {
            StringBuilder p = eu2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(zh9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (zh9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        ci9Var2 = (ci9) ((ArrayList) this.d).get(i7);
                        if (!ci9Var2.s() && ci9Var2.c() == i) {
                            ci9Var2.a(32);
                            ci9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            ci9 ci9Var5 = (ci9) ((ArrayList) this.d).get(i8);
                            if (!ci9Var5.s()) {
                                ci9Var = null;
                                i2 = 1;
                                if (ci9Var5.e == c) {
                                    ci9Var5.a(32);
                                    ci9Var2 = ci9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ci9Var = null;
            i2 = 1;
            ci9Var2 = null;
            i3 = ci9Var2 != null ? i2 : 0;
        } else {
            ci9Var = null;
            i2 = 1;
            i3 = 0;
            ci9Var2 = null;
        }
        if (ci9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ci9Var4 = (ci9) arrayList.get(i9);
                if (!ci9Var4.s() && ci9Var4.c() == i && !ci9Var4.h() && (zh9Var.g || !ci9Var4.j())) {
                    ci9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = ci9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                ci9 X = RecyclerView.X(view);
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
                        ci9Var4 = ci9Var;
                        break;
                    }
                    ci9Var4 = (ci9) arrayList2.get(i11);
                    if (!ci9Var4.h() && ci9Var4.c() == i && !ci9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                ci9 X2 = RecyclerView.X(view);
                d57 d57Var = recyclerView.e;
                ui2 ui2Var = (ui2) d57Var.c;
                int indexOfChild = ((RecyclerView) ((xa8) d57Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ej6.i(view, "view is not a child, cannot hide ");
                    return ci9Var;
                }
                if (!ui2Var.G(indexOfChild)) {
                    cze.f(view, "trying to unhide a view that was not hidden");
                    return ci9Var;
                }
                ui2Var.a(indexOfChild);
                d57Var.s0(view);
                d57 d57Var2 = recyclerView.e;
                ui2 ui2Var2 = (ui2) d57Var2.c;
                int indexOfChild2 = ((RecyclerView) ((xa8) d57Var2.b).b).indexOfChild(view);
                int A = (indexOfChild2 == -1 || ui2Var2.G(indexOfChild2)) ? -1 : indexOfChild2 - ui2Var2.A(indexOfChild2);
                if (A == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    cze.h(sb, recyclerView.F());
                    return ci9Var;
                }
                recyclerView.e.y(A);
                j(view);
                X2.a(8224);
                ci9Var4 = X2;
            }
            if (ci9Var4 != null) {
                if (ci9Var4.j()) {
                    i6 = zh9Var.g;
                } else {
                    int i12 = ci9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ci9Var4 + recyclerView.F());
                    }
                    if (zh9Var.g || recyclerView.x.d(ci9Var4.c) == ci9Var4.f) {
                        gh9 gh9Var = recyclerView.x;
                        if (!gh9Var.b || ci9Var4.e == gh9Var.c(ci9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    ci9Var4.a(4);
                    if (ci9Var4.k()) {
                        recyclerView.removeDetachedView(ci9Var4.a, false);
                        ci9Var4.p.l(ci9Var4);
                    } else if (ci9Var4.s()) {
                        ci9Var4.l &= -33;
                    }
                    i(ci9Var4);
                    ci9Var2 = ci9Var;
                } else {
                    ci9Var2 = ci9Var4;
                    i3 = i2;
                }
            } else {
                ci9Var2 = ci9Var4;
            }
        }
        if (ci9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = eu2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(zh9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            gh9 gh9Var2 = recyclerView.x;
            if (gh9Var2.b) {
                long c2 = gh9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        ci9 ci9Var6 = (ci9) arrayList.get(size5);
                        long j3 = ci9Var6.e;
                        View view2 = ci9Var6.a;
                        if (j3 == c2 && !ci9Var6.s()) {
                            if (d == ci9Var6.f) {
                                ci9Var6.a(32);
                                if (ci9Var6.j() && !zh9Var.g) {
                                    ci9Var6.p(2, 14);
                                }
                                ci9Var2 = ci9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                ci9 X3 = RecyclerView.X(view2);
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
                            ci9 ci9Var7 = (ci9) arrayList2.get(size6);
                            if (ci9Var7.e != c2 || ci9Var7.f()) {
                                size6--;
                            } else if (d == ci9Var7.f) {
                                arrayList2.remove(size6);
                                ci9Var2 = ci9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        ci9Var2 = null;
                    }
                }
                if (ci9Var2 != null) {
                    ci9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (ci9Var2 == null) {
                uh9 uh9Var = (uh9) this.g;
                if (uh9Var == null) {
                    uh9Var = new uh9();
                    this.g = uh9Var;
                }
                th9 th9Var = (th9) uh9Var.a.get(d);
                if (th9Var != null) {
                    ArrayList arrayList5 = th9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((ci9) arrayList5.get(size7)).f()) {
                                ci9Var3 = (ci9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                ci9Var3 = null;
                if (ci9Var3 != null) {
                    ci9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                ci9Var2 = ci9Var3;
            }
            if (ci9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((uh9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                ci9Var = null;
                ci9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(ci9Var2.a);
                if (M != null) {
                    ci9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                th9 b = ((uh9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                ci9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = ci9Var2.a;
        if (i3 != 0 && !zh9Var.g && ci9Var2.e(TLObject.FLAG_13)) {
            ci9Var2.p(0, TLObject.FLAG_13);
            if (zh9Var.j) {
                recyclerView.t0(ci9Var2, recyclerView.g0.l(zh9Var, ci9Var2, lh9.b(ci9Var2) | TLObject.FLAG_12, ci9Var2.d()));
            }
        }
        if (zh9Var.g && ci9Var2.g()) {
            ci9Var2.g = i;
        } else if (!ci9Var2.g() || (ci9Var2.l & 2) != 0 || ci9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            ci9Var2.t = recyclerView;
            int i13 = ci9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((uh9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        oh9Var = (oh9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(oh9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        oh9Var = (oh9) layoutParams;
                    } else {
                        oh9Var = (oh9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(oh9Var);
                    }
                    oh9Var.a = ci9Var2;
                    oh9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return ci9Var2;
                }
            }
            gh9 gh9Var3 = recyclerView.x;
            gh9Var3.getClass();
            ci9Var2.c = f3;
            if (gh9Var3.b) {
                ci9Var2.e = gh9Var3.c(f3);
            }
            ci9Var2.p(i2, 519);
            int i14 = tze.a;
            Trace.beginSection("RV OnBindView");
            gh9Var3.w(ci9Var2, f3, ci9Var2.d());
            ArrayList arrayList6 = ci9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            ci9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof oh9) {
                ((oh9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            th9 b2 = ((uh9) this.g).b(ci9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = cif.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = cif.e(view3);
                Object r4Var = e == null ? ci9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    ci9Var2.a(TLObject.FLAG_14);
                    cif.l(view3, recyclerView.F0.e);
                }
            }
            if (zh9Var.g) {
                ci9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            oh9Var.a = ci9Var2;
            oh9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return ci9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        oh9Var.a = ci9Var2;
        oh9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return ci9Var2;
    }

    public final void l(ci9 ci9Var) {
        if (ci9Var.q) {
            ((ArrayList) this.d).remove(ci9Var);
        } else {
            ((ArrayList) this.c).remove(ci9Var);
        }
        ci9Var.p = null;
        ci9Var.q = false;
        ci9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        nh9 nh9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (nh9Var != null ? nh9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public jj2(et4 et4Var, et4 et4Var2, int i, int i2, t20 t20Var, l40 l40Var, dqe dqeVar, Object obj) {
        this.c = et4Var;
        this.d = et4Var2;
        this.a = i;
        this.b = i2;
        this.e = t20Var;
        this.f = l40Var;
        this.g = dqeVar;
        this.h = obj;
    }

    public jj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
