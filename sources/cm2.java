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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cm2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public cm2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(vo9 vo9Var, boolean z) {
        RecyclerView.p(vo9Var);
        if (vo9Var.e(TLObject.FLAG_14)) {
            vo9Var.p(0, TLObject.FLAG_14);
            b3d.l(vo9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            zn9 zn9Var = recyclerView.x;
            if (zn9Var != null) {
                zn9Var.A(vo9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.C(vo9Var);
            }
        }
        vo9Var.t = null;
        no9 no9Var = (no9) this.g;
        if (no9Var == null) {
            no9Var = new no9();
            this.g = no9Var;
        }
        int i = vo9Var.f;
        ArrayList arrayList = no9Var.b(i).a;
        if (((mo9) no9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        vo9Var.o();
        arrayList.add(vo9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        so9 so9Var = recyclerView.y0;
        if (i >= 0 && i < so9Var.b()) {
            return !so9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = bxb.l(i, "invalid position ", ". State item count is ");
        l.append(so9Var.b());
        l.append(recyclerView.F());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final cm2 c(k30 k30Var) {
        return new cm2((gx4) this.c, (gx4) this.d, this.a, this.b, k30Var, (c50) this.f, (lbc) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((gx4) this.c).t, "audio/raw");
    }

    public final void e(zn9 zn9Var, zn9 zn9Var2) {
        ((ArrayList) this.c).clear();
        f();
        no9 no9Var = (no9) this.g;
        if (no9Var == null) {
            no9Var = new no9();
            this.g = no9Var;
        }
        if (zn9Var != null) {
            no9Var.b--;
        }
        if (no9Var.b == 0) {
            no9Var.a();
        }
        if (zn9Var2 != null) {
            no9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        rp rpVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = rpVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        rpVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((vo9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vo9 X = RecyclerView.X(view);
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
    public final void i(vo9 vo9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        rp rpVar = recyclerView.x0;
        boolean k = vo9Var.k();
        View view = vo9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(vo9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (vo9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + vo9Var + recyclerView.F());
        }
        if (vo9Var.r()) {
            to6.k("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((vo9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = b3d.a;
            if (view.hasTransientState()) {
                z = true;
                if (vo9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || vo9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = vo9Var.c;
                            if (rpVar.b != null) {
                                int i2 = rpVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (rpVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((vo9) arrayList.get(i4)).c;
                                if (rpVar.b == null) {
                                    break;
                                }
                                int i6 = rpVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (rpVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, vo9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(vo9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.C(vo9Var);
                if (r5 && !z3 && z) {
                    vo9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (vo9Var.i()) {
        }
        recyclerView.f.C(vo9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        eo9 eo9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vo9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (eo9Var = recyclerView.g0) != null && !eo9Var.c(X, X.d())) {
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
            to6.k("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final vo9 k(int i, long j) {
        vo9 vo9Var;
        int i2;
        int i3;
        vo9 vo9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        ho9 ho9Var;
        vo9 vo9Var3;
        View view;
        vo9 vo9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        so9 so9Var = recyclerView.y0;
        if (i < 0 || i >= so9Var.b()) {
            StringBuilder p = yw2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(so9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (so9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        vo9Var2 = (vo9) ((ArrayList) this.d).get(i7);
                        if (!vo9Var2.s() && vo9Var2.c() == i) {
                            vo9Var2.a(32);
                            vo9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            vo9 vo9Var5 = (vo9) ((ArrayList) this.d).get(i8);
                            if (!vo9Var5.s()) {
                                vo9Var = null;
                                i2 = 1;
                                if (vo9Var5.e == c) {
                                    vo9Var5.a(32);
                                    vo9Var2 = vo9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            vo9Var = null;
            i2 = 1;
            vo9Var2 = null;
            i3 = vo9Var2 != null ? i2 : 0;
        } else {
            vo9Var = null;
            i2 = 1;
            i3 = 0;
            vo9Var2 = null;
        }
        if (vo9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                vo9Var4 = (vo9) arrayList.get(i9);
                if (!vo9Var4.s() && vo9Var4.c() == i && !vo9Var4.h() && (so9Var.g || !vo9Var4.j())) {
                    vo9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = vo9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                vo9 X = RecyclerView.X(view);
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
                        vo9Var4 = vo9Var;
                        break;
                    }
                    vo9Var4 = (vo9) arrayList2.get(i11);
                    if (!vo9Var4.h() && vo9Var4.c() == i && !vo9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                vo9 X2 = RecyclerView.X(view);
                ma7 ma7Var = recyclerView.e;
                nl2 nl2Var = (nl2) ma7Var.c;
                int indexOfChild = ((RecyclerView) ((ef9) ma7Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    to6.i(view, "view is not a child, cannot hide ");
                    return vo9Var;
                }
                if (!nl2Var.F(indexOfChild)) {
                    qac.f(view, "trying to unhide a view that was not hidden");
                    return vo9Var;
                }
                nl2Var.B(indexOfChild);
                ma7Var.E0(view);
                ma7 ma7Var2 = recyclerView.e;
                nl2 nl2Var2 = (nl2) ma7Var2.c;
                int indexOfChild2 = ((RecyclerView) ((ef9) ma7Var2.b).b).indexOfChild(view);
                int C = (indexOfChild2 == -1 || nl2Var2.F(indexOfChild2)) ? -1 : indexOfChild2 - nl2Var2.C(indexOfChild2);
                if (C == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    qac.i(sb, recyclerView.F());
                    return vo9Var;
                }
                recyclerView.e.t(C);
                j(view);
                X2.a(8224);
                vo9Var4 = X2;
            }
            if (vo9Var4 != null) {
                if (vo9Var4.j()) {
                    i6 = so9Var.g;
                } else {
                    int i12 = vo9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + vo9Var4 + recyclerView.F());
                    }
                    if (so9Var.g || recyclerView.x.d(vo9Var4.c) == vo9Var4.f) {
                        zn9 zn9Var = recyclerView.x;
                        if (!zn9Var.b || vo9Var4.e == zn9Var.c(vo9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    vo9Var4.a(4);
                    if (vo9Var4.k()) {
                        recyclerView.removeDetachedView(vo9Var4.a, false);
                        vo9Var4.p.l(vo9Var4);
                    } else if (vo9Var4.s()) {
                        vo9Var4.l &= -33;
                    }
                    i(vo9Var4);
                    vo9Var2 = vo9Var;
                } else {
                    vo9Var2 = vo9Var4;
                    i3 = i2;
                }
            } else {
                vo9Var2 = vo9Var4;
            }
        }
        if (vo9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = yw2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(so9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            zn9 zn9Var2 = recyclerView.x;
            if (zn9Var2.b) {
                long c2 = zn9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        vo9 vo9Var6 = (vo9) arrayList.get(size5);
                        long j3 = vo9Var6.e;
                        View view2 = vo9Var6.a;
                        if (j3 == c2 && !vo9Var6.s()) {
                            if (d == vo9Var6.f) {
                                vo9Var6.a(32);
                                if (vo9Var6.j() && !so9Var.g) {
                                    vo9Var6.p(2, 14);
                                }
                                vo9Var2 = vo9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                vo9 X3 = RecyclerView.X(view2);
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
                            vo9 vo9Var7 = (vo9) arrayList2.get(size6);
                            if (vo9Var7.e != c2 || vo9Var7.f()) {
                                size6--;
                            } else if (d == vo9Var7.f) {
                                arrayList2.remove(size6);
                                vo9Var2 = vo9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        vo9Var2 = null;
                    }
                }
                if (vo9Var2 != null) {
                    vo9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (vo9Var2 == null) {
                no9 no9Var = (no9) this.g;
                if (no9Var == null) {
                    no9Var = new no9();
                    this.g = no9Var;
                }
                mo9 mo9Var = (mo9) no9Var.a.get(d);
                if (mo9Var != null) {
                    ArrayList arrayList5 = mo9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((vo9) arrayList5.get(size7)).f()) {
                                vo9Var3 = (vo9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                vo9Var3 = null;
                if (vo9Var3 != null) {
                    vo9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                vo9Var2 = vo9Var3;
            }
            if (vo9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((no9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                vo9Var = null;
                vo9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(vo9Var2.a);
                if (M != null) {
                    vo9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                mo9 b = ((no9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                vo9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = vo9Var2.a;
        if (i3 != 0 && !so9Var.g && vo9Var2.e(TLObject.FLAG_13)) {
            vo9Var2.p(0, TLObject.FLAG_13);
            if (so9Var.j) {
                recyclerView.t0(vo9Var2, recyclerView.g0.l(so9Var, vo9Var2, eo9.b(vo9Var2) | TLObject.FLAG_12, vo9Var2.d()));
            }
        }
        if (so9Var.g && vo9Var2.g()) {
            vo9Var2.g = i;
        } else if (!vo9Var2.g() || (vo9Var2.l & 2) != 0 || vo9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            vo9Var2.t = recyclerView;
            int i13 = vo9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((no9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        ho9Var = (ho9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(ho9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        ho9Var = (ho9) layoutParams;
                    } else {
                        ho9Var = (ho9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(ho9Var);
                    }
                    ho9Var.a = vo9Var2;
                    ho9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return vo9Var2;
                }
            }
            zn9 zn9Var3 = recyclerView.x;
            zn9Var3.getClass();
            vo9Var2.c = f3;
            if (zn9Var3.b) {
                vo9Var2.e = zn9Var3.c(f3);
            }
            vo9Var2.p(i2, 519);
            int i14 = alc.a;
            Trace.beginSection("RV OnBindView");
            zn9Var3.w(vo9Var2, f3, vo9Var2.d());
            ArrayList arrayList6 = vo9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            vo9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof ho9) {
                ((ho9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            mo9 b2 = ((no9) this.g).b(vo9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = b3d.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = b3d.e(view3);
                Object r4Var = e == null ? vo9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    vo9Var2.a(TLObject.FLAG_14);
                    b3d.l(view3, recyclerView.F0.e);
                }
            }
            if (so9Var.g) {
                vo9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            ho9Var.a = vo9Var2;
            ho9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return vo9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        ho9Var.a = vo9Var2;
        ho9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return vo9Var2;
    }

    public final void l(vo9 vo9Var) {
        if (vo9Var.q) {
            ((ArrayList) this.d).remove(vo9Var);
        } else {
            ((ArrayList) this.c).remove(vo9Var);
        }
        vo9Var.p = null;
        vo9Var.q = false;
        vo9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        go9 go9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (go9Var != null ? go9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public cm2(gx4 gx4Var, gx4 gx4Var2, int i, int i2, k30 k30Var, c50 c50Var, lbc lbcVar, Object obj) {
        this.c = gx4Var;
        this.d = gx4Var2;
        this.a = i;
        this.b = i2;
        this.e = k30Var;
        this.f = c50Var;
        this.g = lbcVar;
        this.h = obj;
    }

    public cm2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
