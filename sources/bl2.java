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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bl2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public bl2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(co9 co9Var, boolean z) {
        RecyclerView.p(co9Var);
        if (co9Var.e(TLObject.FLAG_14)) {
            co9Var.p(0, TLObject.FLAG_14);
            c2d.l(co9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gn9 gn9Var = recyclerView.x;
            if (gn9Var != null) {
                gn9Var.A(co9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.I(co9Var);
            }
        }
        co9Var.t = null;
        un9 un9Var = (un9) this.g;
        if (un9Var == null) {
            un9Var = new un9();
            this.g = un9Var;
        }
        int i = co9Var.f;
        ArrayList arrayList = un9Var.b(i).a;
        if (((tn9) un9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        co9Var.o();
        arrayList.add(co9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zn9 zn9Var = recyclerView.y0;
        if (i >= 0 && i < zn9Var.b()) {
            return !zn9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = le9.m(i, "invalid position ", ". State item count is ");
        m.append(zn9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final bl2 c(j20 j20Var) {
        return new bl2((ew4) this.c, (ew4) this.d, this.a, this.b, j20Var, (b40) this.f, (uac) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ew4) this.c).t, "audio/raw");
    }

    public final void e(gn9 gn9Var, gn9 gn9Var2) {
        ((ArrayList) this.c).clear();
        f();
        un9 un9Var = (un9) this.g;
        if (un9Var == null) {
            un9Var = new un9();
            this.g = un9Var;
        }
        if (gn9Var != null) {
            un9Var.b--;
        }
        if (un9Var.b == 0) {
            un9Var.a();
        }
        if (gn9Var2 != null) {
            un9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        ro roVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = roVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        roVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((co9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        co9 X = RecyclerView.X(view);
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
    public final void i(co9 co9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ro roVar = recyclerView.x0;
        boolean k = co9Var.k();
        View view = co9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(co9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (co9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + co9Var + recyclerView.F());
        }
        if (co9Var.r()) {
            nn6.k("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((co9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = c2d.a;
            if (view.hasTransientState()) {
                z = true;
                if (co9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || co9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = co9Var.c;
                            if (roVar.b != null) {
                                int i2 = roVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (roVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((co9) arrayList.get(i4)).c;
                                if (roVar.b == null) {
                                    break;
                                }
                                int i6 = roVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (roVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, co9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(co9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.I(co9Var);
                if (r5 && !z3 && z) {
                    co9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (co9Var.i()) {
        }
        recyclerView.f.I(co9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        ln9 ln9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        co9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ln9Var = recyclerView.g0) != null && !ln9Var.c(X, X.d())) {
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
            nn6.k("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final co9 k(int i, long j) {
        co9 co9Var;
        int i2;
        int i3;
        co9 co9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        on9 on9Var;
        co9 co9Var3;
        View view;
        co9 co9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zn9 zn9Var = recyclerView.y0;
        if (i < 0 || i >= zn9Var.b()) {
            StringBuilder p = xv2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(zn9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (zn9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        co9Var2 = (co9) ((ArrayList) this.d).get(i7);
                        if (!co9Var2.s() && co9Var2.c() == i) {
                            co9Var2.a(32);
                            co9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            co9 co9Var5 = (co9) ((ArrayList) this.d).get(i8);
                            if (!co9Var5.s()) {
                                co9Var = null;
                                i2 = 1;
                                if (co9Var5.e == c) {
                                    co9Var5.a(32);
                                    co9Var2 = co9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            co9Var = null;
            i2 = 1;
            co9Var2 = null;
            i3 = co9Var2 != null ? i2 : 0;
        } else {
            co9Var = null;
            i2 = 1;
            i3 = 0;
            co9Var2 = null;
        }
        if (co9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                co9Var4 = (co9) arrayList.get(i9);
                if (!co9Var4.s() && co9Var4.c() == i && !co9Var4.h() && (zn9Var.g || !co9Var4.j())) {
                    co9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = co9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                co9 X = RecyclerView.X(view);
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
                        co9Var4 = co9Var;
                        break;
                    }
                    co9Var4 = (co9) arrayList2.get(i11);
                    if (!co9Var4.h() && co9Var4.c() == i && !co9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                co9 X2 = RecyclerView.X(view);
                p97 p97Var = recyclerView.e;
                mk2 mk2Var = (mk2) p97Var.c;
                int indexOfChild = ((RecyclerView) ((kf8) p97Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    nn6.j(view, "view is not a child, cannot hide ");
                    return co9Var;
                }
                if (!mk2Var.F(indexOfChild)) {
                    nhc.h(view, "trying to unhide a view that was not hidden");
                    return co9Var;
                }
                mk2Var.x(indexOfChild);
                p97Var.D0(view);
                p97 p97Var2 = recyclerView.e;
                mk2 mk2Var2 = (mk2) p97Var2.c;
                int indexOfChild2 = ((RecyclerView) ((kf8) p97Var2.b).b).indexOfChild(view);
                int z2 = (indexOfChild2 == -1 || mk2Var2.F(indexOfChild2)) ? -1 : indexOfChild2 - mk2Var2.z(indexOfChild2);
                if (z2 == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    nhc.l(sb, recyclerView.F());
                    return co9Var;
                }
                recyclerView.e.w(z2);
                j(view);
                X2.a(8224);
                co9Var4 = X2;
            }
            if (co9Var4 != null) {
                if (co9Var4.j()) {
                    i6 = zn9Var.g;
                } else {
                    int i12 = co9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + co9Var4 + recyclerView.F());
                    }
                    if (zn9Var.g || recyclerView.x.d(co9Var4.c) == co9Var4.f) {
                        gn9 gn9Var = recyclerView.x;
                        if (!gn9Var.b || co9Var4.e == gn9Var.c(co9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    co9Var4.a(4);
                    if (co9Var4.k()) {
                        recyclerView.removeDetachedView(co9Var4.a, false);
                        co9Var4.p.l(co9Var4);
                    } else if (co9Var4.s()) {
                        co9Var4.l &= -33;
                    }
                    i(co9Var4);
                    co9Var2 = co9Var;
                } else {
                    co9Var2 = co9Var4;
                    i3 = i2;
                }
            } else {
                co9Var2 = co9Var4;
            }
        }
        if (co9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = xv2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(zn9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            gn9 gn9Var2 = recyclerView.x;
            if (gn9Var2.b) {
                long c2 = gn9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        co9 co9Var6 = (co9) arrayList.get(size5);
                        long j3 = co9Var6.e;
                        View view2 = co9Var6.a;
                        if (j3 == c2 && !co9Var6.s()) {
                            if (d == co9Var6.f) {
                                co9Var6.a(32);
                                if (co9Var6.j() && !zn9Var.g) {
                                    co9Var6.p(2, 14);
                                }
                                co9Var2 = co9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                co9 X3 = RecyclerView.X(view2);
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
                            co9 co9Var7 = (co9) arrayList2.get(size6);
                            if (co9Var7.e != c2 || co9Var7.f()) {
                                size6--;
                            } else if (d == co9Var7.f) {
                                arrayList2.remove(size6);
                                co9Var2 = co9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        co9Var2 = null;
                    }
                }
                if (co9Var2 != null) {
                    co9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (co9Var2 == null) {
                un9 un9Var = (un9) this.g;
                if (un9Var == null) {
                    un9Var = new un9();
                    this.g = un9Var;
                }
                tn9 tn9Var = (tn9) un9Var.a.get(d);
                if (tn9Var != null) {
                    ArrayList arrayList5 = tn9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((co9) arrayList5.get(size7)).f()) {
                                co9Var3 = (co9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                co9Var3 = null;
                if (co9Var3 != null) {
                    co9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                co9Var2 = co9Var3;
            }
            if (co9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((un9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                co9Var = null;
                co9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(co9Var2.a);
                if (M != null) {
                    co9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                tn9 b = ((un9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                co9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = co9Var2.a;
        if (i3 != 0 && !zn9Var.g && co9Var2.e(TLObject.FLAG_13)) {
            co9Var2.p(0, TLObject.FLAG_13);
            if (zn9Var.j) {
                recyclerView.t0(co9Var2, recyclerView.g0.l(zn9Var, co9Var2, ln9.b(co9Var2) | TLObject.FLAG_12, co9Var2.d()));
            }
        }
        if (zn9Var.g && co9Var2.g()) {
            co9Var2.g = i;
        } else if (!co9Var2.g() || (co9Var2.l & 2) != 0 || co9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            co9Var2.t = recyclerView;
            int i13 = co9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((un9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        on9Var = (on9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(on9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        on9Var = (on9) layoutParams;
                    } else {
                        on9Var = (on9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(on9Var);
                    }
                    on9Var.a = co9Var2;
                    on9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return co9Var2;
                }
            }
            gn9 gn9Var3 = recyclerView.x;
            gn9Var3.getClass();
            co9Var2.c = f3;
            if (gn9Var3.b) {
                co9Var2.e = gn9Var3.c(f3);
            }
            co9Var2.p(i2, 519);
            int i14 = gkc.a;
            Trace.beginSection("RV OnBindView");
            gn9Var3.w(co9Var2, f3, co9Var2.d());
            ArrayList arrayList6 = co9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            co9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof on9) {
                ((on9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            tn9 b2 = ((un9) this.g).b(co9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = c2d.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = c2d.e(view3);
                Object r4Var = e == null ? co9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    co9Var2.a(TLObject.FLAG_14);
                    c2d.l(view3, recyclerView.F0.e);
                }
            }
            if (zn9Var.g) {
                co9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            on9Var.a = co9Var2;
            on9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return co9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        on9Var.a = co9Var2;
        on9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return co9Var2;
    }

    public final void l(co9 co9Var) {
        if (co9Var.q) {
            ((ArrayList) this.d).remove(co9Var);
        } else {
            ((ArrayList) this.c).remove(co9Var);
        }
        co9Var.p = null;
        co9Var.q = false;
        co9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        nn9 nn9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (nn9Var != null ? nn9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public bl2(ew4 ew4Var, ew4 ew4Var2, int i, int i2, j20 j20Var, b40 b40Var, uac uacVar, Object obj) {
        this.c = ew4Var;
        this.d = ew4Var2;
        this.a = i;
        this.b = i2;
        this.e = j20Var;
        this.f = b40Var;
        this.g = uacVar;
        this.h = obj;
    }

    public bl2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
