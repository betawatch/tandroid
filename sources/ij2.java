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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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

    public final void a(ef9 ef9Var, boolean z) {
        RecyclerView.n(ef9Var);
        if (ef9Var.e(TLObject.FLAG_14)) {
            ef9Var.p(0, TLObject.FLAG_14);
            gpc.l(ef9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            ie9 ie9Var = recyclerView.x;
            if (ie9Var != null) {
                ie9Var.A(ef9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(ef9Var);
            }
        }
        ef9Var.t = null;
        we9 we9Var = (we9) this.g;
        if (we9Var == null) {
            we9Var = new we9();
            this.g = we9Var;
        }
        int i = ef9Var.f;
        ArrayList arrayList = we9Var.b(i).a;
        if (((ve9) we9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ef9Var.o();
        arrayList.add(ef9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        bf9 bf9Var = recyclerView.v0;
        if (i >= 0 && i < bf9Var.b()) {
            return !bf9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = to9.m(i, "invalid position ", ". State item count is ");
        m.append(bf9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final ij2 c(v10 v10Var) {
        return new ij2((or4) this.c, (or4) this.d, this.a, this.b, v10Var, (n30) this.f, (uzb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((or4) this.c).t, "audio/raw");
    }

    public final void e(ie9 ie9Var, ie9 ie9Var2) {
        ((ArrayList) this.c).clear();
        f();
        we9 we9Var = (we9) this.g;
        if (we9Var == null) {
            we9Var = new we9();
            this.g = we9Var;
        }
        if (ie9Var != null) {
            we9Var.b--;
        }
        if (we9Var.b == 0) {
            we9Var.a();
        }
        if (ie9Var2 != null) {
            we9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        io ioVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = ioVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        ioVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ef9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ef9 V = RecyclerView.V(view);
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
    public final void i(ef9 ef9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        io ioVar = recyclerView.u0;
        boolean k = ef9Var.k();
        View view = ef9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ef9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ef9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ef9Var + recyclerView.D());
        }
        if (ef9Var.r()) {
            eg6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((ef9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = gpc.a;
            if (view.hasTransientState()) {
                z = true;
                if (ef9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || ef9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = ef9Var.c;
                            if (ioVar.b != null) {
                                int i2 = ioVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (ioVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((ef9) arrayList.get(i4)).c;
                                if (ioVar.b == null) {
                                    break;
                                }
                                int i6 = ioVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (ioVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, ef9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(ef9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.r(ef9Var);
                if (r5 && !z3 && z) {
                    ef9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (ef9Var.i()) {
        }
        recyclerView.f.r(ef9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        ne9 ne9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ef9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (ne9Var = recyclerView.d0) != null && !ne9Var.c(V, V.d())) {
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
            eg6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final ef9 k(int i, long j) {
        ef9 ef9Var;
        int i2;
        int i3;
        ef9 ef9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        qe9 qe9Var;
        ef9 ef9Var3;
        View view;
        ef9 ef9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        bf9 bf9Var = recyclerView.v0;
        if (i < 0 || i >= bf9Var.b()) {
            StringBuilder o = gu2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(bf9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (bf9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        ef9Var2 = (ef9) ((ArrayList) this.d).get(i7);
                        if (!ef9Var2.s() && ef9Var2.c() == i) {
                            ef9Var2.a(32);
                            ef9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            ef9 ef9Var5 = (ef9) ((ArrayList) this.d).get(i8);
                            if (!ef9Var5.s()) {
                                ef9Var = null;
                                i2 = 1;
                                if (ef9Var5.e == c) {
                                    ef9Var5.a(32);
                                    ef9Var2 = ef9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ef9Var = null;
            i2 = 1;
            ef9Var2 = null;
            i3 = ef9Var2 != null ? i2 : 0;
        } else {
            ef9Var = null;
            i2 = 1;
            i3 = 0;
            ef9Var2 = null;
        }
        if (ef9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ef9Var4 = (ef9) arrayList.get(i9);
                if (!ef9Var4.s() && ef9Var4.c() == i && !ef9Var4.h() && (bf9Var.g || !ef9Var4.j())) {
                    ef9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = ef9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                ef9 V = RecyclerView.V(view);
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
                        ef9Var4 = ef9Var;
                        break;
                    }
                    ef9Var4 = (ef9) arrayList2.get(i11);
                    if (!ef9Var4.h() && ef9Var4.c() == i && !ef9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                ef9 V2 = RecyclerView.V(view);
                f27 f27Var = recyclerView.e;
                ti2 ti2Var = (ti2) f27Var.c;
                int indexOfChild = ((RecyclerView) ((n59) f27Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    eg6.h(view, "view is not a child, cannot hide ");
                    return ef9Var;
                }
                if (!ti2Var.x(indexOfChild)) {
                    lec.e(view, "trying to unhide a view that was not hidden");
                    return ef9Var;
                }
                ti2Var.a(indexOfChild);
                f27Var.A0(view);
                f27 f27Var2 = recyclerView.e;
                ti2 ti2Var2 = (ti2) f27Var2.c;
                int indexOfChild2 = ((RecyclerView) ((n59) f27Var2.b).b).indexOfChild(view);
                int s = (indexOfChild2 == -1 || ti2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - ti2Var2.s(indexOfChild2);
                if (s == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    lec.h(sb, recyclerView.D());
                    return ef9Var;
                }
                recyclerView.e.A(s);
                j(view);
                V2.a(8224);
                ef9Var4 = V2;
            }
            if (ef9Var4 != null) {
                if (ef9Var4.j()) {
                    i6 = bf9Var.g;
                } else {
                    int i12 = ef9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ef9Var4 + recyclerView.D());
                    }
                    if (bf9Var.g || recyclerView.x.d(ef9Var4.c) == ef9Var4.f) {
                        ie9 ie9Var = recyclerView.x;
                        if (!ie9Var.b || ef9Var4.e == ie9Var.c(ef9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    ef9Var4.a(4);
                    if (ef9Var4.k()) {
                        recyclerView.removeDetachedView(ef9Var4.a, false);
                        ef9Var4.p.l(ef9Var4);
                    } else if (ef9Var4.s()) {
                        ef9Var4.l &= -33;
                    }
                    i(ef9Var4);
                    ef9Var2 = ef9Var;
                } else {
                    ef9Var2 = ef9Var4;
                    i3 = i2;
                }
            } else {
                ef9Var2 = ef9Var4;
            }
        }
        if (ef9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = gu2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(bf9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            ie9 ie9Var2 = recyclerView.x;
            if (ie9Var2.b) {
                long c2 = ie9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        ef9 ef9Var6 = (ef9) arrayList.get(size5);
                        long j3 = ef9Var6.e;
                        View view2 = ef9Var6.a;
                        if (j3 == c2 && !ef9Var6.s()) {
                            if (d == ef9Var6.f) {
                                ef9Var6.a(32);
                                if (ef9Var6.j() && !bf9Var.g) {
                                    ef9Var6.p(2, 14);
                                }
                                ef9Var2 = ef9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                ef9 V3 = RecyclerView.V(view2);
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
                            ef9 ef9Var7 = (ef9) arrayList2.get(size6);
                            if (ef9Var7.e != c2 || ef9Var7.f()) {
                                size6--;
                            } else if (d == ef9Var7.f) {
                                arrayList2.remove(size6);
                                ef9Var2 = ef9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        ef9Var2 = null;
                    }
                }
                if (ef9Var2 != null) {
                    ef9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (ef9Var2 == null) {
                we9 we9Var = (we9) this.g;
                if (we9Var == null) {
                    we9Var = new we9();
                    this.g = we9Var;
                }
                ve9 ve9Var = (ve9) we9Var.a.get(d);
                if (ve9Var != null) {
                    ArrayList arrayList5 = ve9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((ef9) arrayList5.get(size7)).f()) {
                                ef9Var3 = (ef9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                ef9Var3 = null;
                if (ef9Var3 != null) {
                    ef9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                ef9Var2 = ef9Var3;
            }
            if (ef9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((we9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                ef9Var = null;
                ef9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(ef9Var2.a);
                if (K != null) {
                    ef9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                ve9 b = ((we9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                ef9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = ef9Var2.a;
        if (i3 != 0 && !bf9Var.g && ef9Var2.e(TLObject.FLAG_13)) {
            ef9Var2.p(0, TLObject.FLAG_13);
            if (bf9Var.j) {
                recyclerView.r0(ef9Var2, recyclerView.d0.l(bf9Var, ef9Var2, ne9.b(ef9Var2) | TLObject.FLAG_12, ef9Var2.d()));
            }
        }
        if (bf9Var.g && ef9Var2.g()) {
            ef9Var2.g = i;
        } else if (!ef9Var2.g() || (ef9Var2.l & 2) != 0 || ef9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            ef9Var2.t = recyclerView;
            int i13 = ef9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((we9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        qe9Var = (qe9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(qe9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        qe9Var = (qe9) layoutParams;
                    } else {
                        qe9Var = (qe9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(qe9Var);
                    }
                    qe9Var.a = ef9Var2;
                    qe9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return ef9Var2;
                }
            }
            ie9 ie9Var3 = recyclerView.x;
            ie9Var3.getClass();
            ef9Var2.c = f3;
            if (ie9Var3.b) {
                ef9Var2.e = ie9Var3.c(f3);
            }
            ef9Var2.p(i2, 519);
            int i14 = f9c.a;
            Trace.beginSection("RV OnBindView");
            ie9Var3.u(ef9Var2, f3, ef9Var2.d());
            ArrayList arrayList6 = ef9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            ef9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof qe9) {
                ((qe9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            ve9 b2 = ((we9) this.g).b(ef9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = gpc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = gpc.e(view3);
                Object r4Var = e == null ? ef9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    ef9Var2.a(TLObject.FLAG_14);
                    gpc.l(view3, recyclerView.C0.e);
                }
            }
            if (bf9Var.g) {
                ef9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            qe9Var.a = ef9Var2;
            qe9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return ef9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        qe9Var.a = ef9Var2;
        qe9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return ef9Var2;
    }

    public final void l(ef9 ef9Var) {
        if (ef9Var.q) {
            ((ArrayList) this.d).remove(ef9Var);
        } else {
            ((ArrayList) this.c).remove(ef9Var);
        }
        ef9Var.p = null;
        ef9Var.q = false;
        ef9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        pe9 pe9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (pe9Var != null ? pe9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ij2(or4 or4Var, or4 or4Var2, int i, int i2, v10 v10Var, n30 n30Var, uzb uzbVar, Object obj) {
        this.c = or4Var;
        this.d = or4Var2;
        this.a = i;
        this.b = i2;
        this.e = v10Var;
        this.f = n30Var;
        this.g = uzbVar;
        this.h = obj;
    }

    public ij2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
