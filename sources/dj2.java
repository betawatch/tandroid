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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public final void a(ue9 ue9Var, boolean z) {
        RecyclerView.n(ue9Var);
        if (ue9Var.e(TLObject.FLAG_14)) {
            ue9Var.p(0, TLObject.FLAG_14);
            zoc.l(ue9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            yd9 yd9Var = recyclerView.x;
            if (yd9Var != null) {
                yd9Var.A(ue9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.w(ue9Var);
            }
        }
        ue9Var.t = null;
        me9 me9Var = (me9) this.g;
        if (me9Var == null) {
            me9Var = new me9();
            this.g = me9Var;
        }
        int i = ue9Var.f;
        ArrayList arrayList = me9Var.b(i).a;
        if (((le9) me9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ue9Var.o();
        arrayList.add(ue9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        re9 re9Var = recyclerView.v0;
        if (i >= 0 && i < re9Var.b()) {
            return !re9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = io9.l(i, "invalid position ", ". State item count is ");
        l.append(re9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final dj2 c(q10 q10Var) {
        return new dj2((mr4) this.c, (mr4) this.d, this.a, this.b, q10Var, (i30) this.f, (nzb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((mr4) this.c).t, "audio/raw");
    }

    public final void e(yd9 yd9Var, yd9 yd9Var2) {
        ((ArrayList) this.c).clear();
        f();
        me9 me9Var = (me9) this.g;
        if (me9Var == null) {
            me9Var = new me9();
            this.g = me9Var;
        }
        if (yd9Var != null) {
            me9Var.b--;
        }
        if (me9Var.b == 0) {
            me9Var.a();
        }
        if (yd9Var2 != null) {
            me9Var.b++;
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
        a((ue9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ue9 V = RecyclerView.V(view);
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
    public final void i(ue9 ue9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        co coVar = recyclerView.u0;
        boolean k = ue9Var.k();
        View view = ue9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ue9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ue9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ue9Var + recyclerView.D());
        }
        if (ue9Var.r()) {
            zf6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((ue9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = zoc.a;
            if (view.hasTransientState()) {
                z = true;
                if (ue9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || ue9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = ue9Var.c;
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
                                int i5 = ((ue9) arrayList.get(i4)).c;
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
                        arrayList.add(size, ue9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(ue9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.w(ue9Var);
                if (r5 && !z3 && z) {
                    ue9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (ue9Var.i()) {
        }
        recyclerView.f.w(ue9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        de9 de9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ue9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (de9Var = recyclerView.d0) != null && !de9Var.c(V, V.d())) {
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
            zf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final ue9 k(int i, long j) {
        ue9 ue9Var;
        int i2;
        int i3;
        ue9 ue9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        ge9 ge9Var;
        ue9 ue9Var3;
        View view;
        ue9 ue9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        re9 re9Var = recyclerView.v0;
        if (i < 0 || i >= re9Var.b()) {
            StringBuilder o = zt2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(re9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (re9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        ue9Var2 = (ue9) ((ArrayList) this.d).get(i7);
                        if (!ue9Var2.s() && ue9Var2.c() == i) {
                            ue9Var2.a(32);
                            ue9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            ue9 ue9Var5 = (ue9) ((ArrayList) this.d).get(i8);
                            if (!ue9Var5.s()) {
                                ue9Var = null;
                                i2 = 1;
                                if (ue9Var5.e == c) {
                                    ue9Var5.a(32);
                                    ue9Var2 = ue9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ue9Var = null;
            i2 = 1;
            ue9Var2 = null;
            i3 = ue9Var2 != null ? i2 : 0;
        } else {
            ue9Var = null;
            i2 = 1;
            i3 = 0;
            ue9Var2 = null;
        }
        if (ue9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ue9Var4 = (ue9) arrayList.get(i9);
                if (!ue9Var4.s() && ue9Var4.c() == i && !ue9Var4.h() && (re9Var.g || !ue9Var4.j())) {
                    ue9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = ue9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                ue9 V = RecyclerView.V(view);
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
                        ue9Var4 = ue9Var;
                        break;
                    }
                    ue9Var4 = (ue9) arrayList2.get(i11);
                    if (!ue9Var4.h() && ue9Var4.c() == i && !ue9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                ue9 V2 = RecyclerView.V(view);
                z17 z17Var = recyclerView.e;
                oi2 oi2Var = (oi2) z17Var.c;
                int indexOfChild = ((RecyclerView) ((e59) z17Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    zf6.h(view, "view is not a child, cannot hide ");
                    return ue9Var;
                }
                if (!oi2Var.x(indexOfChild)) {
                    ucc.e(view, "trying to unhide a view that was not hidden");
                    return ue9Var;
                }
                oi2Var.a(indexOfChild);
                z17Var.C0(view);
                z17 z17Var2 = recyclerView.e;
                oi2 oi2Var2 = (oi2) z17Var2.c;
                int indexOfChild2 = ((RecyclerView) ((e59) z17Var2.b).b).indexOfChild(view);
                int s = (indexOfChild2 == -1 || oi2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - oi2Var2.s(indexOfChild2);
                if (s == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    ucc.h(sb, recyclerView.D());
                    return ue9Var;
                }
                recyclerView.e.B(s);
                j(view);
                V2.a(8224);
                ue9Var4 = V2;
            }
            if (ue9Var4 != null) {
                if (ue9Var4.j()) {
                    i6 = re9Var.g;
                } else {
                    int i12 = ue9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ue9Var4 + recyclerView.D());
                    }
                    if (re9Var.g || recyclerView.x.d(ue9Var4.c) == ue9Var4.f) {
                        yd9 yd9Var = recyclerView.x;
                        if (!yd9Var.b || ue9Var4.e == yd9Var.c(ue9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    ue9Var4.a(4);
                    if (ue9Var4.k()) {
                        recyclerView.removeDetachedView(ue9Var4.a, false);
                        ue9Var4.p.l(ue9Var4);
                    } else if (ue9Var4.s()) {
                        ue9Var4.l &= -33;
                    }
                    i(ue9Var4);
                    ue9Var2 = ue9Var;
                } else {
                    ue9Var2 = ue9Var4;
                    i3 = i2;
                }
            } else {
                ue9Var2 = ue9Var4;
            }
        }
        if (ue9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = zt2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(re9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            yd9 yd9Var2 = recyclerView.x;
            if (yd9Var2.b) {
                long c2 = yd9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        ue9 ue9Var6 = (ue9) arrayList.get(size5);
                        long j3 = ue9Var6.e;
                        View view2 = ue9Var6.a;
                        if (j3 == c2 && !ue9Var6.s()) {
                            if (d == ue9Var6.f) {
                                ue9Var6.a(32);
                                if (ue9Var6.j() && !re9Var.g) {
                                    ue9Var6.p(2, 14);
                                }
                                ue9Var2 = ue9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                ue9 V3 = RecyclerView.V(view2);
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
                            ue9 ue9Var7 = (ue9) arrayList2.get(size6);
                            if (ue9Var7.e != c2 || ue9Var7.f()) {
                                size6--;
                            } else if (d == ue9Var7.f) {
                                arrayList2.remove(size6);
                                ue9Var2 = ue9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        ue9Var2 = null;
                    }
                }
                if (ue9Var2 != null) {
                    ue9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (ue9Var2 == null) {
                me9 me9Var = (me9) this.g;
                if (me9Var == null) {
                    me9Var = new me9();
                    this.g = me9Var;
                }
                le9 le9Var = (le9) me9Var.a.get(d);
                if (le9Var != null) {
                    ArrayList arrayList5 = le9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((ue9) arrayList5.get(size7)).f()) {
                                ue9Var3 = (ue9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                ue9Var3 = null;
                if (ue9Var3 != null) {
                    ue9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                ue9Var2 = ue9Var3;
            }
            if (ue9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((me9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                ue9Var = null;
                ue9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(ue9Var2.a);
                if (K != null) {
                    ue9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                le9 b = ((me9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                ue9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = ue9Var2.a;
        if (i3 != 0 && !re9Var.g && ue9Var2.e(TLObject.FLAG_13)) {
            ue9Var2.p(0, TLObject.FLAG_13);
            if (re9Var.j) {
                recyclerView.r0(ue9Var2, recyclerView.d0.l(re9Var, ue9Var2, de9.b(ue9Var2) | TLObject.FLAG_12, ue9Var2.d()));
            }
        }
        if (re9Var.g && ue9Var2.g()) {
            ue9Var2.g = i;
        } else if (!ue9Var2.g() || (ue9Var2.l & 2) != 0 || ue9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            ue9Var2.t = recyclerView;
            int i13 = ue9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((me9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        ge9Var = (ge9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(ge9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        ge9Var = (ge9) layoutParams;
                    } else {
                        ge9Var = (ge9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(ge9Var);
                    }
                    ge9Var.a = ue9Var2;
                    ge9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return ue9Var2;
                }
            }
            yd9 yd9Var3 = recyclerView.x;
            yd9Var3.getClass();
            ue9Var2.c = f3;
            if (yd9Var3.b) {
                ue9Var2.e = yd9Var3.c(f3);
            }
            ue9Var2.p(i2, 519);
            int i14 = z8c.a;
            Trace.beginSection("RV OnBindView");
            yd9Var3.w(ue9Var2, f3, ue9Var2.d());
            ArrayList arrayList6 = ue9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            ue9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof ge9) {
                ((ge9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            le9 b2 = ((me9) this.g).b(ue9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = zoc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = zoc.e(view3);
                Object r4Var = e == null ? ue9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    ue9Var2.a(TLObject.FLAG_14);
                    zoc.l(view3, recyclerView.C0.e);
                }
            }
            if (re9Var.g) {
                ue9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            ge9Var.a = ue9Var2;
            ge9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return ue9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        ge9Var.a = ue9Var2;
        ge9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return ue9Var2;
    }

    public final void l(ue9 ue9Var) {
        if (ue9Var.q) {
            ((ArrayList) this.d).remove(ue9Var);
        } else {
            ((ArrayList) this.c).remove(ue9Var);
        }
        ue9Var.p = null;
        ue9Var.q = false;
        ue9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        fe9 fe9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (fe9Var != null ? fe9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public dj2(mr4 mr4Var, mr4 mr4Var2, int i, int i2, q10 q10Var, i30 i30Var, nzb nzbVar, Object obj) {
        this.c = mr4Var;
        this.d = mr4Var2;
        this.a = i;
        this.b = i2;
        this.e = q10Var;
        this.f = i30Var;
        this.g = nzbVar;
        this.h = obj;
    }

    public dj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
