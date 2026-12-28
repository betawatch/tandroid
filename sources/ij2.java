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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ij2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ij2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(kg9 kg9Var, boolean z) {
        RecyclerView.p(kg9Var);
        if (kg9Var.e(TLObject.FLAG_14)) {
            kg9Var.p(0, TLObject.FLAG_14);
            fef.l(kg9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            of9 of9Var = recyclerView.x;
            if (of9Var != null) {
                of9Var.A(kg9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.L0(kg9Var);
            }
        }
        kg9Var.t = null;
        cg9 cg9Var = (cg9) this.g;
        if (cg9Var == null) {
            cg9Var = new cg9();
            this.g = cg9Var;
        }
        int i = kg9Var.f;
        ArrayList arrayList = cg9Var.b(i).a;
        if (((bg9) cg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        kg9Var.o();
        arrayList.add(kg9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        hg9 hg9Var = recyclerView.y0;
        if (i >= 0 && i < hg9Var.b()) {
            return !hg9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = emb.m(i, "invalid position ", ". State item count is ");
        m.append(hg9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final ij2 c(t20 t20Var) {
        return new ij2((dt4) this.c, (dt4) this.d, this.a, this.b, t20Var, (l40) this.f, (cne) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((dt4) this.c).t, "audio/raw");
    }

    public final void e(of9 of9Var, of9 of9Var2) {
        ((ArrayList) this.c).clear();
        f();
        cg9 cg9Var = (cg9) this.g;
        if (cg9Var == null) {
            cg9Var = new cg9();
            this.g = cg9Var;
        }
        if (of9Var != null) {
            cg9Var.b--;
        }
        if (cg9Var.b == 0) {
            cg9Var.a();
        }
        if (of9Var2 != null) {
            cg9Var.b++;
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
        a((kg9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        kg9 X = RecyclerView.X(view);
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
    public final void i(kg9 kg9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        cp cpVar = recyclerView.x0;
        boolean k = kg9Var.k();
        View view = kg9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(kg9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (kg9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + kg9Var + recyclerView.F());
        }
        if (kg9Var.r()) {
            ji6.l("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((kg9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = fef.a;
            if (view.hasTransientState()) {
                z = true;
                if (kg9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || kg9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = kg9Var.c;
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
                                int i5 = ((kg9) arrayList.get(i4)).c;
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
                        arrayList.add(size, kg9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(kg9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.L0(kg9Var);
                if (r5 && !z3 && z) {
                    kg9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (kg9Var.i()) {
        }
        recyclerView.f.L0(kg9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        tf9 tf9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        kg9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (tf9Var = recyclerView.g0) != null && !tf9Var.c(X, X.d())) {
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
            ji6.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final kg9 k(int i, long j) {
        kg9 kg9Var;
        int i2;
        int i3;
        kg9 kg9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        wf9 wf9Var;
        kg9 kg9Var3;
        View view;
        kg9 kg9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        hg9 hg9Var = recyclerView.y0;
        if (i < 0 || i >= hg9Var.b()) {
            StringBuilder p = du2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(hg9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (hg9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        kg9Var2 = (kg9) ((ArrayList) this.d).get(i7);
                        if (!kg9Var2.s() && kg9Var2.c() == i) {
                            kg9Var2.a(32);
                            kg9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            kg9 kg9Var5 = (kg9) ((ArrayList) this.d).get(i8);
                            if (!kg9Var5.s()) {
                                kg9Var = null;
                                i2 = 1;
                                if (kg9Var5.e == c) {
                                    kg9Var5.a(32);
                                    kg9Var2 = kg9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            kg9Var = null;
            i2 = 1;
            kg9Var2 = null;
            i3 = kg9Var2 != null ? i2 : 0;
        } else {
            kg9Var = null;
            i2 = 1;
            i3 = 0;
            kg9Var2 = null;
        }
        if (kg9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                kg9Var4 = (kg9) arrayList.get(i9);
                if (!kg9Var4.s() && kg9Var4.c() == i && !kg9Var4.h() && (hg9Var.g || !kg9Var4.j())) {
                    kg9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = kg9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                kg9 X = RecyclerView.X(view);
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
                        kg9Var4 = kg9Var;
                        break;
                    }
                    kg9Var4 = (kg9) arrayList2.get(i11);
                    if (!kg9Var4.h() && kg9Var4.c() == i && !kg9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                kg9 X2 = RecyclerView.X(view);
                w37 w37Var = recyclerView.e;
                ti2 ti2Var = (ti2) w37Var.c;
                int indexOfChild = ((RecyclerView) ((f98) w37Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ji6.j(view, "view is not a child, cannot hide ");
                    return kg9Var;
                }
                if (!ti2Var.G(indexOfChild)) {
                    wte.h(view, "trying to unhide a view that was not hidden");
                    return kg9Var;
                }
                ti2Var.a(indexOfChild);
                w37Var.s0(view);
                w37 w37Var2 = recyclerView.e;
                ti2 ti2Var2 = (ti2) w37Var2.c;
                int indexOfChild2 = ((RecyclerView) ((f98) w37Var2.b).b).indexOfChild(view);
                int A = (indexOfChild2 == -1 || ti2Var2.G(indexOfChild2)) ? -1 : indexOfChild2 - ti2Var2.A(indexOfChild2);
                if (A == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    wte.j(sb, recyclerView.F());
                    return kg9Var;
                }
                recyclerView.e.y(A);
                j(view);
                X2.a(8224);
                kg9Var4 = X2;
            }
            if (kg9Var4 != null) {
                if (kg9Var4.j()) {
                    i6 = hg9Var.g;
                } else {
                    int i12 = kg9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + kg9Var4 + recyclerView.F());
                    }
                    if (hg9Var.g || recyclerView.x.d(kg9Var4.c) == kg9Var4.f) {
                        of9 of9Var = recyclerView.x;
                        if (!of9Var.b || kg9Var4.e == of9Var.c(kg9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    kg9Var4.a(4);
                    if (kg9Var4.k()) {
                        recyclerView.removeDetachedView(kg9Var4.a, false);
                        kg9Var4.p.l(kg9Var4);
                    } else if (kg9Var4.s()) {
                        kg9Var4.l &= -33;
                    }
                    i(kg9Var4);
                    kg9Var2 = kg9Var;
                } else {
                    kg9Var2 = kg9Var4;
                    i3 = i2;
                }
            } else {
                kg9Var2 = kg9Var4;
            }
        }
        if (kg9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = du2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(hg9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            of9 of9Var2 = recyclerView.x;
            if (of9Var2.b) {
                long c2 = of9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        kg9 kg9Var6 = (kg9) arrayList.get(size5);
                        long j3 = kg9Var6.e;
                        View view2 = kg9Var6.a;
                        if (j3 == c2 && !kg9Var6.s()) {
                            if (d == kg9Var6.f) {
                                kg9Var6.a(32);
                                if (kg9Var6.j() && !hg9Var.g) {
                                    kg9Var6.p(2, 14);
                                }
                                kg9Var2 = kg9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                kg9 X3 = RecyclerView.X(view2);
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
                            kg9 kg9Var7 = (kg9) arrayList2.get(size6);
                            if (kg9Var7.e != c2 || kg9Var7.f()) {
                                size6--;
                            } else if (d == kg9Var7.f) {
                                arrayList2.remove(size6);
                                kg9Var2 = kg9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        kg9Var2 = null;
                    }
                }
                if (kg9Var2 != null) {
                    kg9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (kg9Var2 == null) {
                cg9 cg9Var = (cg9) this.g;
                if (cg9Var == null) {
                    cg9Var = new cg9();
                    this.g = cg9Var;
                }
                bg9 bg9Var = (bg9) cg9Var.a.get(d);
                if (bg9Var != null) {
                    ArrayList arrayList5 = bg9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((kg9) arrayList5.get(size7)).f()) {
                                kg9Var3 = (kg9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                kg9Var3 = null;
                if (kg9Var3 != null) {
                    kg9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                kg9Var2 = kg9Var3;
            }
            if (kg9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((cg9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                kg9Var = null;
                kg9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(kg9Var2.a);
                if (M != null) {
                    kg9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                bg9 b = ((cg9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                kg9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = kg9Var2.a;
        if (i3 != 0 && !hg9Var.g && kg9Var2.e(TLObject.FLAG_13)) {
            kg9Var2.p(0, TLObject.FLAG_13);
            if (hg9Var.j) {
                recyclerView.t0(kg9Var2, recyclerView.g0.l(hg9Var, kg9Var2, tf9.b(kg9Var2) | TLObject.FLAG_12, kg9Var2.d()));
            }
        }
        if (hg9Var.g && kg9Var2.g()) {
            kg9Var2.g = i;
        } else if (!kg9Var2.g() || (kg9Var2.l & 2) != 0 || kg9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            kg9Var2.t = recyclerView;
            int i13 = kg9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((cg9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        wf9Var = (wf9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(wf9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        wf9Var = (wf9) layoutParams;
                    } else {
                        wf9Var = (wf9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(wf9Var);
                    }
                    wf9Var.a = kg9Var2;
                    wf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return kg9Var2;
                }
            }
            of9 of9Var3 = recyclerView.x;
            of9Var3.getClass();
            kg9Var2.c = f3;
            if (of9Var3.b) {
                kg9Var2.e = of9Var3.c(f3);
            }
            kg9Var2.p(i2, 519);
            int i14 = pwe.a;
            Trace.beginSection("RV OnBindView");
            of9Var3.w(kg9Var2, f3, kg9Var2.d());
            ArrayList arrayList6 = kg9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            kg9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof wf9) {
                ((wf9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            bg9 b2 = ((cg9) this.g).b(kg9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = fef.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = fef.e(view3);
                Object r4Var = e == null ? kg9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    kg9Var2.a(TLObject.FLAG_14);
                    fef.l(view3, recyclerView.F0.e);
                }
            }
            if (hg9Var.g) {
                kg9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            wf9Var.a = kg9Var2;
            wf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return kg9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        wf9Var.a = kg9Var2;
        wf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return kg9Var2;
    }

    public final void l(kg9 kg9Var) {
        if (kg9Var.q) {
            ((ArrayList) this.d).remove(kg9Var);
        } else {
            ((ArrayList) this.c).remove(kg9Var);
        }
        kg9Var.p = null;
        kg9Var.q = false;
        kg9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        vf9 vf9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (vf9Var != null ? vf9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ij2(dt4 dt4Var, dt4 dt4Var2, int i, int i2, t20 t20Var, l40 l40Var, cne cneVar, Object obj) {
        this.c = dt4Var;
        this.d = dt4Var2;
        this.a = i;
        this.b = i2;
        this.e = t20Var;
        this.f = l40Var;
        this.g = cneVar;
        this.h = obj;
    }

    public ij2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
