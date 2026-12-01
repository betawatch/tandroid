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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qi2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public qi2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(yc9 yc9Var, boolean z) {
        RecyclerView.n(yc9Var);
        if (yc9Var.e(TLObject.FLAG_14)) {
            yc9Var.p(0, TLObject.FLAG_14);
            lmc.l(yc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            bc9 bc9Var = recyclerView.x;
            if (bc9Var != null) {
                bc9Var.A(yc9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(yc9Var);
            }
        }
        yc9Var.t = null;
        qc9 qc9Var = (qc9) this.g;
        if (qc9Var == null) {
            qc9Var = new qc9();
            this.g = qc9Var;
        }
        int i = yc9Var.f;
        ArrayList arrayList = qc9Var.b(i).a;
        if (((pc9) qc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        yc9Var.o();
        arrayList.add(yc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vc9 vc9Var = recyclerView.v0;
        if (i >= 0 && i < vc9Var.b()) {
            return !vc9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = mm9.l(i, "invalid position ", ". State item count is ");
        l.append(vc9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final qi2 c(c10 c10Var) {
        return new qi2((kq4) this.c, (kq4) this.d, this.a, this.b, c10Var, (u20) this.f, (cxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((kq4) this.c).t, "audio/raw");
    }

    public final void e(bc9 bc9Var, bc9 bc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        qc9 qc9Var = (qc9) this.g;
        if (qc9Var == null) {
            qc9Var = new qc9();
            this.g = qc9Var;
        }
        if (bc9Var != null) {
            qc9Var.b--;
        }
        if (qc9Var.b == 0) {
            qc9Var.a();
        }
        if (bc9Var2 != null) {
            qc9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        on onVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = onVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        onVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((yc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        yc9 V = RecyclerView.V(view);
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
    public final void i(yc9 yc9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        on onVar = recyclerView.u0;
        boolean k = yc9Var.k();
        View view = yc9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(yc9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (yc9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + yc9Var + recyclerView.D());
        }
        if (yc9Var.r()) {
            ue6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((yc9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = lmc.a;
            if (view.hasTransientState()) {
                z = true;
                if (yc9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || yc9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = yc9Var.c;
                            if (onVar.b != null) {
                                int i2 = onVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (onVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((yc9) arrayList.get(i4)).c;
                                if (onVar.b == null) {
                                    break;
                                }
                                int i6 = onVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (onVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, yc9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(yc9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.p(yc9Var);
                if (r5 && !z3 && z) {
                    yc9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (yc9Var.i()) {
        }
        recyclerView.f.p(yc9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        gc9 gc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        yc9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (gc9Var = recyclerView.d0) != null && !gc9Var.c(V, V.d())) {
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
            ue6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final yc9 k(int i, long j) {
        yc9 yc9Var;
        int i2;
        int i3;
        yc9 yc9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        kc9 kc9Var;
        yc9 yc9Var3;
        View view;
        yc9 yc9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vc9 vc9Var = recyclerView.v0;
        if (i < 0 || i >= vc9Var.b()) {
            StringBuilder o = et2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(vc9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (vc9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        yc9Var2 = (yc9) ((ArrayList) this.d).get(i7);
                        if (!yc9Var2.s() && yc9Var2.c() == i) {
                            yc9Var2.a(32);
                            yc9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            yc9 yc9Var5 = (yc9) ((ArrayList) this.d).get(i8);
                            if (!yc9Var5.s()) {
                                yc9Var = null;
                                i2 = 1;
                                if (yc9Var5.e == c) {
                                    yc9Var5.a(32);
                                    yc9Var2 = yc9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            yc9Var = null;
            i2 = 1;
            yc9Var2 = null;
            i3 = yc9Var2 != null ? i2 : 0;
        } else {
            yc9Var = null;
            i2 = 1;
            i3 = 0;
            yc9Var2 = null;
        }
        if (yc9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                yc9Var4 = (yc9) arrayList.get(i9);
                if (!yc9Var4.s() && yc9Var4.c() == i && !yc9Var4.h() && (vc9Var.g || !yc9Var4.j())) {
                    yc9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = yc9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                yc9 V = RecyclerView.V(view);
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
                        yc9Var4 = yc9Var;
                        break;
                    }
                    yc9Var4 = (yc9) arrayList2.get(i11);
                    if (!yc9Var4.h() && yc9Var4.c() == i && !yc9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                yc9 V2 = RecyclerView.V(view);
                v07 v07Var = recyclerView.e;
                bi2 bi2Var = (bi2) v07Var.c;
                int indexOfChild = ((RecyclerView) ((ac9) v07Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ue6.h(view, "view is not a child, cannot hide ");
                    return yc9Var;
                }
                if (!bi2Var.w(indexOfChild)) {
                    qmb.f(view, "trying to unhide a view that was not hidden");
                    return yc9Var;
                }
                bi2Var.a(indexOfChild);
                v07Var.C0(view);
                v07 v07Var2 = recyclerView.e;
                bi2 bi2Var2 = (bi2) v07Var2.c;
                int indexOfChild2 = ((RecyclerView) ((ac9) v07Var2.b).b).indexOfChild(view);
                int s = (indexOfChild2 == -1 || bi2Var2.w(indexOfChild2)) ? -1 : indexOfChild2 - bi2Var2.s(indexOfChild2);
                if (s == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    kic.h(sb, recyclerView.D());
                    return yc9Var;
                }
                recyclerView.e.B(s);
                j(view);
                V2.a(8224);
                yc9Var4 = V2;
            }
            if (yc9Var4 != null) {
                if (yc9Var4.j()) {
                    i6 = vc9Var.g;
                } else {
                    int i12 = yc9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + yc9Var4 + recyclerView.D());
                    }
                    if (vc9Var.g || recyclerView.x.d(yc9Var4.c) == yc9Var4.f) {
                        bc9 bc9Var = recyclerView.x;
                        if (!bc9Var.b || yc9Var4.e == bc9Var.c(yc9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    yc9Var4.a(4);
                    if (yc9Var4.k()) {
                        recyclerView.removeDetachedView(yc9Var4.a, false);
                        yc9Var4.p.l(yc9Var4);
                    } else if (yc9Var4.s()) {
                        yc9Var4.l &= -33;
                    }
                    i(yc9Var4);
                    yc9Var2 = yc9Var;
                } else {
                    yc9Var2 = yc9Var4;
                    i3 = i2;
                }
            } else {
                yc9Var2 = yc9Var4;
            }
        }
        if (yc9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = et2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(vc9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            bc9 bc9Var2 = recyclerView.x;
            if (bc9Var2.b) {
                long c2 = bc9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        yc9 yc9Var6 = (yc9) arrayList.get(size5);
                        long j3 = yc9Var6.e;
                        View view2 = yc9Var6.a;
                        if (j3 == c2 && !yc9Var6.s()) {
                            if (d == yc9Var6.f) {
                                yc9Var6.a(32);
                                if (yc9Var6.j() && !vc9Var.g) {
                                    yc9Var6.p(2, 14);
                                }
                                yc9Var2 = yc9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                yc9 V3 = RecyclerView.V(view2);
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
                            yc9 yc9Var7 = (yc9) arrayList2.get(size6);
                            if (yc9Var7.e != c2 || yc9Var7.f()) {
                                size6--;
                            } else if (d == yc9Var7.f) {
                                arrayList2.remove(size6);
                                yc9Var2 = yc9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        yc9Var2 = null;
                    }
                }
                if (yc9Var2 != null) {
                    yc9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (yc9Var2 == null) {
                qc9 qc9Var = (qc9) this.g;
                if (qc9Var == null) {
                    qc9Var = new qc9();
                    this.g = qc9Var;
                }
                pc9 pc9Var = (pc9) qc9Var.a.get(d);
                if (pc9Var != null) {
                    ArrayList arrayList5 = pc9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((yc9) arrayList5.get(size7)).f()) {
                                yc9Var3 = (yc9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                yc9Var3 = null;
                if (yc9Var3 != null) {
                    yc9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                yc9Var2 = yc9Var3;
            }
            if (yc9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((qc9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                yc9Var = null;
                yc9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(yc9Var2.a);
                if (K != null) {
                    yc9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                pc9 b = ((qc9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                yc9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = yc9Var2.a;
        if (i3 != 0 && !vc9Var.g && yc9Var2.e(TLObject.FLAG_13)) {
            yc9Var2.p(0, TLObject.FLAG_13);
            if (vc9Var.j) {
                recyclerView.r0(yc9Var2, recyclerView.d0.l(vc9Var, yc9Var2, gc9.b(yc9Var2) | TLObject.FLAG_12, yc9Var2.d()));
            }
        }
        if (vc9Var.g && yc9Var2.g()) {
            yc9Var2.g = i;
        } else if (!yc9Var2.g() || (yc9Var2.l & 2) != 0 || yc9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            yc9Var2.t = recyclerView;
            int i13 = yc9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((qc9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        kc9Var = (kc9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(kc9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        kc9Var = (kc9) layoutParams;
                    } else {
                        kc9Var = (kc9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(kc9Var);
                    }
                    kc9Var.a = yc9Var2;
                    kc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return yc9Var2;
                }
            }
            bc9 bc9Var3 = recyclerView.x;
            bc9Var3.getClass();
            yc9Var2.c = f3;
            if (bc9Var3.b) {
                yc9Var2.e = bc9Var3.c(f3);
            }
            yc9Var2.p(i2, 519);
            int i14 = q6c.a;
            Trace.beginSection("RV OnBindView");
            bc9Var3.v(yc9Var2, f3, yc9Var2.d());
            ArrayList arrayList6 = yc9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            yc9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof kc9) {
                ((kc9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            pc9 b2 = ((qc9) this.g).b(yc9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = lmc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = lmc.e(view3);
                Object r4Var = e == null ? yc9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    yc9Var2.a(TLObject.FLAG_14);
                    lmc.l(view3, recyclerView.C0.e);
                }
            }
            if (vc9Var.g) {
                yc9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            kc9Var.a = yc9Var2;
            kc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return yc9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        kc9Var.a = yc9Var2;
        kc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return yc9Var2;
    }

    public final void l(yc9 yc9Var) {
        if (yc9Var.q) {
            ((ArrayList) this.d).remove(yc9Var);
        } else {
            ((ArrayList) this.c).remove(yc9Var);
        }
        yc9Var.p = null;
        yc9Var.q = false;
        yc9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        jc9 jc9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (jc9Var != null ? jc9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public qi2(kq4 kq4Var, kq4 kq4Var2, int i, int i2, c10 c10Var, u20 u20Var, cxb cxbVar, Object obj) {
        this.c = kq4Var;
        this.d = kq4Var2;
        this.a = i;
        this.b = i2;
        this.e = c10Var;
        this.f = u20Var;
        this.g = cxbVar;
        this.h = obj;
    }

    public qi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
