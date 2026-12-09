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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public mj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(ig9 ig9Var, boolean z) {
        RecyclerView.n(ig9Var);
        if (ig9Var.e(TLObject.FLAG_14)) {
            ig9Var.p(0, TLObject.FLAG_14);
            aqc.l(ig9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            mf9 mf9Var = recyclerView.x;
            if (mf9Var != null) {
                mf9Var.A(ig9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.s(ig9Var);
            }
        }
        ig9Var.t = null;
        ag9 ag9Var = (ag9) this.g;
        if (ag9Var == null) {
            ag9Var = new ag9();
            this.g = ag9Var;
        }
        int i = ig9Var.f;
        ArrayList arrayList = ag9Var.b(i).a;
        if (((zf9) ag9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ig9Var.o();
        arrayList.add(ig9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        fg9 fg9Var = recyclerView.v0;
        if (i >= 0 && i < fg9Var.b()) {
            return !fg9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = op9.m(i, "invalid position ", ". State item count is ");
        m.append(fg9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final mj2 c(a20 a20Var) {
        return new mj2((ur4) this.c, (ur4) this.d, this.a, this.b, a20Var, (s30) this.f, (o0c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ur4) this.c).t, "audio/raw");
    }

    public final void e(mf9 mf9Var, mf9 mf9Var2) {
        ((ArrayList) this.c).clear();
        f();
        ag9 ag9Var = (ag9) this.g;
        if (ag9Var == null) {
            ag9Var = new ag9();
            this.g = ag9Var;
        }
        if (mf9Var != null) {
            ag9Var.b--;
        }
        if (ag9Var.b == 0) {
            ag9Var.a();
        }
        if (mf9Var2 != null) {
            ag9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        po poVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = poVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        poVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ig9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ig9 V = RecyclerView.V(view);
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
    public final void i(ig9 ig9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        po poVar = recyclerView.u0;
        boolean k = ig9Var.k();
        View view = ig9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ig9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ig9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ig9Var + recyclerView.D());
        }
        if (ig9Var.r()) {
            jh6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((ig9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = aqc.a;
            if (view.hasTransientState()) {
                z = true;
                if (ig9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || ig9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = ig9Var.c;
                            if (poVar.b != null) {
                                int i2 = poVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (poVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((ig9) arrayList.get(i4)).c;
                                if (poVar.b == null) {
                                    break;
                                }
                                int i6 = poVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (poVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, ig9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(ig9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.s(ig9Var);
                if (r5 && !z3 && z) {
                    ig9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (ig9Var.i()) {
        }
        recyclerView.f.s(ig9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        rf9 rf9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ig9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (rf9Var = recyclerView.d0) != null && !rf9Var.c(V, V.d())) {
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
            jh6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final ig9 k(int i, long j) {
        ig9 ig9Var;
        int i2;
        int i3;
        ig9 ig9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        uf9 uf9Var;
        ig9 ig9Var3;
        View view;
        ig9 ig9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        fg9 fg9Var = recyclerView.v0;
        if (i < 0 || i >= fg9Var.b()) {
            StringBuilder o = lu2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(fg9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (fg9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        ig9Var2 = (ig9) ((ArrayList) this.d).get(i7);
                        if (!ig9Var2.s() && ig9Var2.c() == i) {
                            ig9Var2.a(32);
                            ig9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            ig9 ig9Var5 = (ig9) ((ArrayList) this.d).get(i8);
                            if (!ig9Var5.s()) {
                                ig9Var = null;
                                i2 = 1;
                                if (ig9Var5.e == c) {
                                    ig9Var5.a(32);
                                    ig9Var2 = ig9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ig9Var = null;
            i2 = 1;
            ig9Var2 = null;
            i3 = ig9Var2 != null ? i2 : 0;
        } else {
            ig9Var = null;
            i2 = 1;
            i3 = 0;
            ig9Var2 = null;
        }
        if (ig9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ig9Var4 = (ig9) arrayList.get(i9);
                if (!ig9Var4.s() && ig9Var4.c() == i && !ig9Var4.h() && (fg9Var.g || !ig9Var4.j())) {
                    ig9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = ig9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                ig9 V = RecyclerView.V(view);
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
                        ig9Var4 = ig9Var;
                        break;
                    }
                    ig9Var4 = (ig9) arrayList2.get(i11);
                    if (!ig9Var4.h() && ig9Var4.c() == i && !ig9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                ig9 V2 = RecyclerView.V(view);
                j37 j37Var = recyclerView.e;
                xi2 xi2Var = (xi2) j37Var.c;
                int indexOfChild = ((RecyclerView) ((wl8) j37Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    jh6.i(view, "view is not a child, cannot hide ");
                    return ig9Var;
                }
                if (!xi2Var.x(indexOfChild)) {
                    ffc.e(view, "trying to unhide a view that was not hidden");
                    return ig9Var;
                }
                xi2Var.a(indexOfChild);
                j37Var.C0(view);
                j37 j37Var2 = recyclerView.e;
                xi2 xi2Var2 = (xi2) j37Var2.c;
                int indexOfChild2 = ((RecyclerView) ((wl8) j37Var2.b).b).indexOfChild(view);
                int q = (indexOfChild2 == -1 || xi2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - xi2Var2.q(indexOfChild2);
                if (q == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    ffc.h(sb, recyclerView.D());
                    return ig9Var;
                }
                recyclerView.e.B(q);
                j(view);
                V2.a(8224);
                ig9Var4 = V2;
            }
            if (ig9Var4 != null) {
                if (ig9Var4.j()) {
                    i6 = fg9Var.g;
                } else {
                    int i12 = ig9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ig9Var4 + recyclerView.D());
                    }
                    if (fg9Var.g || recyclerView.x.d(ig9Var4.c) == ig9Var4.f) {
                        mf9 mf9Var = recyclerView.x;
                        if (!mf9Var.b || ig9Var4.e == mf9Var.c(ig9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    ig9Var4.a(4);
                    if (ig9Var4.k()) {
                        recyclerView.removeDetachedView(ig9Var4.a, false);
                        ig9Var4.p.l(ig9Var4);
                    } else if (ig9Var4.s()) {
                        ig9Var4.l &= -33;
                    }
                    i(ig9Var4);
                    ig9Var2 = ig9Var;
                } else {
                    ig9Var2 = ig9Var4;
                    i3 = i2;
                }
            } else {
                ig9Var2 = ig9Var4;
            }
        }
        if (ig9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = lu2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(fg9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            mf9 mf9Var2 = recyclerView.x;
            if (mf9Var2.b) {
                long c2 = mf9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        ig9 ig9Var6 = (ig9) arrayList.get(size5);
                        long j3 = ig9Var6.e;
                        View view2 = ig9Var6.a;
                        if (j3 == c2 && !ig9Var6.s()) {
                            if (d == ig9Var6.f) {
                                ig9Var6.a(32);
                                if (ig9Var6.j() && !fg9Var.g) {
                                    ig9Var6.p(2, 14);
                                }
                                ig9Var2 = ig9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                ig9 V3 = RecyclerView.V(view2);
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
                            ig9 ig9Var7 = (ig9) arrayList2.get(size6);
                            if (ig9Var7.e != c2 || ig9Var7.f()) {
                                size6--;
                            } else if (d == ig9Var7.f) {
                                arrayList2.remove(size6);
                                ig9Var2 = ig9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        ig9Var2 = null;
                    }
                }
                if (ig9Var2 != null) {
                    ig9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (ig9Var2 == null) {
                ag9 ag9Var = (ag9) this.g;
                if (ag9Var == null) {
                    ag9Var = new ag9();
                    this.g = ag9Var;
                }
                zf9 zf9Var = (zf9) ag9Var.a.get(d);
                if (zf9Var != null) {
                    ArrayList arrayList5 = zf9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((ig9) arrayList5.get(size7)).f()) {
                                ig9Var3 = (ig9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                ig9Var3 = null;
                if (ig9Var3 != null) {
                    ig9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                ig9Var2 = ig9Var3;
            }
            if (ig9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((ag9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                ig9Var = null;
                ig9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(ig9Var2.a);
                if (K != null) {
                    ig9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                zf9 b = ((ag9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                ig9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = ig9Var2.a;
        if (i3 != 0 && !fg9Var.g && ig9Var2.e(TLObject.FLAG_13)) {
            ig9Var2.p(0, TLObject.FLAG_13);
            if (fg9Var.j) {
                recyclerView.r0(ig9Var2, recyclerView.d0.l(fg9Var, ig9Var2, rf9.b(ig9Var2) | TLObject.FLAG_12, ig9Var2.d()));
            }
        }
        if (fg9Var.g && ig9Var2.g()) {
            ig9Var2.g = i;
        } else if (!ig9Var2.g() || (ig9Var2.l & 2) != 0 || ig9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            ig9Var2.t = recyclerView;
            int i13 = ig9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((ag9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        uf9Var = (uf9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(uf9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        uf9Var = (uf9) layoutParams;
                    } else {
                        uf9Var = (uf9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(uf9Var);
                    }
                    uf9Var.a = ig9Var2;
                    uf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return ig9Var2;
                }
            }
            mf9 mf9Var3 = recyclerView.x;
            mf9Var3.getClass();
            ig9Var2.c = f3;
            if (mf9Var3.b) {
                ig9Var2.e = mf9Var3.c(f3);
            }
            ig9Var2.p(i2, 519);
            int i14 = z9c.a;
            Trace.beginSection("RV OnBindView");
            mf9Var3.u(ig9Var2, f3, ig9Var2.d());
            ArrayList arrayList6 = ig9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            ig9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof uf9) {
                ((uf9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            zf9 b2 = ((ag9) this.g).b(ig9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = aqc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = aqc.e(view3);
                Object r4Var = e == null ? ig9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    ig9Var2.a(TLObject.FLAG_14);
                    aqc.l(view3, recyclerView.C0.e);
                }
            }
            if (fg9Var.g) {
                ig9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            uf9Var.a = ig9Var2;
            uf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return ig9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        uf9Var.a = ig9Var2;
        uf9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return ig9Var2;
    }

    public final void l(ig9 ig9Var) {
        if (ig9Var.q) {
            ((ArrayList) this.d).remove(ig9Var);
        } else {
            ((ArrayList) this.c).remove(ig9Var);
        }
        ig9Var.p = null;
        ig9Var.q = false;
        ig9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        tf9 tf9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (tf9Var != null ? tf9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public mj2(ur4 ur4Var, ur4 ur4Var2, int i, int i2, a20 a20Var, s30 s30Var, o0c o0cVar, Object obj) {
        this.c = ur4Var;
        this.d = ur4Var2;
        this.a = i;
        this.b = i2;
        this.e = a20Var;
        this.f = s30Var;
        this.g = o0cVar;
        this.h = obj;
    }

    public mj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
