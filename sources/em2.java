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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class em2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public em2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(vp9 vp9Var, boolean z) {
        RecyclerView.p(vp9Var);
        if (vp9Var.e(TLObject.FLAG_14)) {
            vp9Var.p(0, TLObject.FLAG_14);
            m4d.l(vp9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            zo9 zo9Var = recyclerView.x;
            if (zo9Var != null) {
                zo9Var.A(vp9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.C(vp9Var);
            }
        }
        vp9Var.t = null;
        np9 np9Var = (np9) this.g;
        if (np9Var == null) {
            np9Var = new np9();
            this.g = np9Var;
        }
        int i = vp9Var.f;
        ArrayList arrayList = np9Var.b(i).a;
        if (((mp9) np9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        vp9Var.o();
        arrayList.add(vp9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        sp9 sp9Var = recyclerView.y0;
        if (i >= 0 && i < sp9Var.b()) {
            return !sp9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder k = xyb.k(i, "invalid position ", ". State item count is ");
        k.append(sp9Var.b());
        k.append(recyclerView.F());
        throw new IndexOutOfBoundsException(k.toString());
    }

    public final em2 c(k30 k30Var) {
        return new em2((ix4) this.c, (ix4) this.d, this.a, this.b, k30Var, (c50) this.f, (wcc) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ix4) this.c).t, "audio/raw");
    }

    public final void e(zo9 zo9Var, zo9 zo9Var2) {
        ((ArrayList) this.c).clear();
        f();
        np9 np9Var = (np9) this.g;
        if (np9Var == null) {
            np9Var = new np9();
            this.g = np9Var;
        }
        if (zo9Var != null) {
            np9Var.b--;
        }
        if (np9Var.b == 0) {
            np9Var.a();
        }
        if (zo9Var2 != null) {
            np9Var.b++;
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
        a((vp9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vp9 X = RecyclerView.X(view);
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
    public final void i(vp9 vp9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        rp rpVar = recyclerView.x0;
        boolean k = vp9Var.k();
        View view = vp9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(vp9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (vp9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + vp9Var + recyclerView.F());
        }
        if (vp9Var.r()) {
            wo6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((vp9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = m4d.a;
            if (view.hasTransientState()) {
                z = true;
                if (vp9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || vp9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = vp9Var.c;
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
                                int i5 = ((vp9) arrayList.get(i4)).c;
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
                        arrayList.add(size, vp9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(vp9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.C(vp9Var);
                if (r5 && !z3 && z) {
                    vp9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (vp9Var.i()) {
        }
        recyclerView.f.C(vp9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        ep9 ep9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vp9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ep9Var = recyclerView.g0) != null && !ep9Var.c(X, X.d())) {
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
            wo6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final vp9 k(int i, long j) {
        vp9 vp9Var;
        int i2;
        int i3;
        vp9 vp9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        hp9 hp9Var;
        vp9 vp9Var3;
        View view;
        vp9 vp9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        sp9 sp9Var = recyclerView.y0;
        if (i < 0 || i >= sp9Var.b()) {
            StringBuilder p = ax2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(sp9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (sp9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        vp9Var2 = (vp9) ((ArrayList) this.d).get(i7);
                        if (!vp9Var2.s() && vp9Var2.c() == i) {
                            vp9Var2.a(32);
                            vp9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            vp9 vp9Var5 = (vp9) ((ArrayList) this.d).get(i8);
                            if (!vp9Var5.s()) {
                                vp9Var = null;
                                i2 = 1;
                                if (vp9Var5.e == c) {
                                    vp9Var5.a(32);
                                    vp9Var2 = vp9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            vp9Var = null;
            i2 = 1;
            vp9Var2 = null;
            i3 = vp9Var2 != null ? i2 : 0;
        } else {
            vp9Var = null;
            i2 = 1;
            i3 = 0;
            vp9Var2 = null;
        }
        if (vp9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                vp9Var4 = (vp9) arrayList.get(i9);
                if (!vp9Var4.s() && vp9Var4.c() == i && !vp9Var4.h() && (sp9Var.g || !vp9Var4.j())) {
                    vp9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = vp9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                vp9 X = RecyclerView.X(view);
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
                        vp9Var4 = vp9Var;
                        break;
                    }
                    vp9Var4 = (vp9) arrayList2.get(i11);
                    if (!vp9Var4.h() && vp9Var4.c() == i && !vp9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                vp9 X2 = RecyclerView.X(view);
                bb7 bb7Var = recyclerView.e;
                pl2 pl2Var = (pl2) bb7Var.c;
                int indexOfChild = ((RecyclerView) ((eg9) bb7Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    wo6.i(view, "view is not a child, cannot hide ");
                    return vp9Var;
                }
                if (!pl2Var.F(indexOfChild)) {
                    w5c.g(view, "trying to unhide a view that was not hidden");
                    return vp9Var;
                }
                pl2Var.B(indexOfChild);
                bb7Var.E0(view);
                bb7 bb7Var2 = recyclerView.e;
                pl2 pl2Var2 = (pl2) bb7Var2.c;
                int indexOfChild2 = ((RecyclerView) ((eg9) bb7Var2.b).b).indexOfChild(view);
                int C = (indexOfChild2 == -1 || pl2Var2.F(indexOfChild2)) ? -1 : indexOfChild2 - pl2Var2.C(indexOfChild2);
                if (C == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    w5c.k(sb, recyclerView.F());
                    return vp9Var;
                }
                recyclerView.e.t(C);
                j(view);
                X2.a(8224);
                vp9Var4 = X2;
            }
            if (vp9Var4 != null) {
                if (vp9Var4.j()) {
                    i6 = sp9Var.g;
                } else {
                    int i12 = vp9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + vp9Var4 + recyclerView.F());
                    }
                    if (sp9Var.g || recyclerView.x.d(vp9Var4.c) == vp9Var4.f) {
                        zo9 zo9Var = recyclerView.x;
                        if (!zo9Var.b || vp9Var4.e == zo9Var.c(vp9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    vp9Var4.a(4);
                    if (vp9Var4.k()) {
                        recyclerView.removeDetachedView(vp9Var4.a, false);
                        vp9Var4.p.l(vp9Var4);
                    } else if (vp9Var4.s()) {
                        vp9Var4.l &= -33;
                    }
                    i(vp9Var4);
                    vp9Var2 = vp9Var;
                } else {
                    vp9Var2 = vp9Var4;
                    i3 = i2;
                }
            } else {
                vp9Var2 = vp9Var4;
            }
        }
        if (vp9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = ax2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(sp9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            zo9 zo9Var2 = recyclerView.x;
            if (zo9Var2.b) {
                long c2 = zo9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        vp9 vp9Var6 = (vp9) arrayList.get(size5);
                        long j3 = vp9Var6.e;
                        View view2 = vp9Var6.a;
                        if (j3 == c2 && !vp9Var6.s()) {
                            if (d == vp9Var6.f) {
                                vp9Var6.a(32);
                                if (vp9Var6.j() && !sp9Var.g) {
                                    vp9Var6.p(2, 14);
                                }
                                vp9Var2 = vp9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                vp9 X3 = RecyclerView.X(view2);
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
                            vp9 vp9Var7 = (vp9) arrayList2.get(size6);
                            if (vp9Var7.e != c2 || vp9Var7.f()) {
                                size6--;
                            } else if (d == vp9Var7.f) {
                                arrayList2.remove(size6);
                                vp9Var2 = vp9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        vp9Var2 = null;
                    }
                }
                if (vp9Var2 != null) {
                    vp9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (vp9Var2 == null) {
                np9 np9Var = (np9) this.g;
                if (np9Var == null) {
                    np9Var = new np9();
                    this.g = np9Var;
                }
                mp9 mp9Var = (mp9) np9Var.a.get(d);
                if (mp9Var != null) {
                    ArrayList arrayList5 = mp9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((vp9) arrayList5.get(size7)).f()) {
                                vp9Var3 = (vp9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                vp9Var3 = null;
                if (vp9Var3 != null) {
                    vp9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                vp9Var2 = vp9Var3;
            }
            if (vp9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((np9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                vp9Var = null;
                vp9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(vp9Var2.a);
                if (M != null) {
                    vp9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                mp9 b = ((np9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                vp9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = vp9Var2.a;
        if (i3 != 0 && !sp9Var.g && vp9Var2.e(TLObject.FLAG_13)) {
            vp9Var2.p(0, TLObject.FLAG_13);
            if (sp9Var.j) {
                recyclerView.t0(vp9Var2, recyclerView.g0.l(sp9Var, vp9Var2, ep9.b(vp9Var2) | TLObject.FLAG_12, vp9Var2.d()));
            }
        }
        if (sp9Var.g && vp9Var2.g()) {
            vp9Var2.g = i;
        } else if (!vp9Var2.g() || (vp9Var2.l & 2) != 0 || vp9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            vp9Var2.t = recyclerView;
            int i13 = vp9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((np9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        hp9Var = (hp9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(hp9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        hp9Var = (hp9) layoutParams;
                    } else {
                        hp9Var = (hp9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(hp9Var);
                    }
                    hp9Var.a = vp9Var2;
                    hp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return vp9Var2;
                }
            }
            zo9 zo9Var3 = recyclerView.x;
            zo9Var3.getClass();
            vp9Var2.c = f3;
            if (zo9Var3.b) {
                vp9Var2.e = zo9Var3.c(f3);
            }
            vp9Var2.p(i2, 519);
            int i14 = kmc.a;
            Trace.beginSection("RV OnBindView");
            zo9Var3.w(vp9Var2, f3, vp9Var2.d());
            ArrayList arrayList6 = vp9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            vp9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof hp9) {
                ((hp9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            mp9 b2 = ((np9) this.g).b(vp9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = m4d.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = m4d.e(view3);
                Object r4Var = e == null ? vp9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    vp9Var2.a(TLObject.FLAG_14);
                    m4d.l(view3, recyclerView.F0.e);
                }
            }
            if (sp9Var.g) {
                vp9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            hp9Var.a = vp9Var2;
            hp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return vp9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        hp9Var.a = vp9Var2;
        hp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return vp9Var2;
    }

    public final void l(vp9 vp9Var) {
        if (vp9Var.q) {
            ((ArrayList) this.d).remove(vp9Var);
        } else {
            ((ArrayList) this.c).remove(vp9Var);
        }
        vp9Var.p = null;
        vp9Var.q = false;
        vp9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        gp9 gp9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (gp9Var != null ? gp9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public em2(ix4 ix4Var, ix4 ix4Var2, int i, int i2, k30 k30Var, c50 c50Var, wcc wccVar, Object obj) {
        this.c = ix4Var;
        this.d = ix4Var2;
        this.a = i;
        this.b = i2;
        this.e = k30Var;
        this.f = c50Var;
        this.g = wccVar;
        this.h = obj;
    }

    public em2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
