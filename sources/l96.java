// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class l96 extends pe9 {
    public int A;
    public k96 B;
    public final h96 C;
    public final i96 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public j96 p;
    public vt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public l96(int i, boolean z) {
        this.o = true;
        this.r = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = true;
        this.A = TLObject.FLAG_31;
        this.B = null;
        h96 h96Var = new h96();
        h96Var.c();
        this.C = h96Var;
        this.D = new i96();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(bf9 bf9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        vt2 vt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || bf9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((qe9) J0.getLayoutParams()).b() - ((qe9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(vt2Var.k(), vt2Var.a(I0) - vt2Var.d(J0));
    }

    public final int B0(bf9 bf9Var) {
        if (r() != 0) {
            F0();
            vt2 vt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && bf9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (bf9Var.b() - Math.max(((qe9) J0.getLayoutParams()).b(), ((qe9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((qe9) J0.getLayoutParams()).b(), ((qe9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(vt2Var.a(I0) - vt2Var.d(J0)) / (Math.abs(((qe9) J0.getLayoutParams()).b() - ((qe9) I0.getLayoutParams()).b()) + 1))) + (vt2Var.j() - vt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(bf9 bf9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        vt2 vt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || bf9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return bf9Var.b();
        }
        return (int) (((vt2Var.a(I0) - vt2Var.d(J0)) / (Math.abs(((qe9) J0.getLayoutParams()).b() - ((qe9) I0.getLayoutParams()).b()) + 1)) * bf9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < pe9.G(q(0))) != this.v ? -1 : 1;
        return !this.o ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int E0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 17) {
                    if (this.o) {
                        return TLObject.FLAG_31;
                    }
                    return -1;
                }
                if (i == 33) {
                    if (this.o) {
                        return -1;
                    }
                    return TLObject.FLAG_31;
                }
                if (i != 66) {
                    if (i != 130 || !this.o) {
                        return TLObject.FLAG_31;
                    }
                } else if (this.o) {
                    return TLObject.FLAG_31;
                }
            } else if (!this.o && X0()) {
                return -1;
            }
        } else if (this.o || !X0()) {
            return -1;
        }
        return 1;
    }

    public final void F0() {
        if (this.p == null) {
            j96 j96Var = new j96();
            j96Var.a = true;
            j96Var.h = 0;
            j96Var.i = 0;
            j96Var.k = null;
            this.p = j96Var;
        }
    }

    public final int G0(ij2 ij2Var, j96 j96Var, bf9 bf9Var, boolean z) {
        int i = j96Var.c;
        int i2 = j96Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                j96Var.g = i2 + i;
            }
            b1(ij2Var, j96Var);
        }
        int i3 = j96Var.c + j96Var.h;
        while (true) {
            if ((!j96Var.l && i3 <= 0) || !j96Var.b(bf9Var)) {
                break;
            }
            i96 i96Var = this.D;
            i96Var.a = 0;
            i96Var.b = false;
            i96Var.c = false;
            i96Var.d = false;
            Y0(ij2Var, bf9Var, j96Var, i96Var);
            if (!i96Var.b) {
                int i4 = j96Var.b;
                int i5 = i96Var.a;
                j96Var.b = (j96Var.f * i5) + i4;
                if (!i96Var.c || j96Var.k != null || !bf9Var.g) {
                    j96Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = j96Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    j96Var.g = i7;
                    int i8 = j96Var.c;
                    if (i8 < 0) {
                        j96Var.g = i7 + i8;
                    }
                    b1(ij2Var, j96Var);
                }
                if (z && i96Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - j96Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((qe9) O0.getLayoutParams()).b();
    }

    public final View I0(boolean z) {
        return this.v ? O0(0, r(), z, true) : O0(r() - 1, -1, z, true);
    }

    public final View J0(boolean z) {
        return this.v ? O0(r() - 1, -1, z, true) : O0(0, r(), z, true);
    }

    public final int K0() {
        View O0 = O0(0, r(), false, true);
        if (O0 == null) {
            return -1;
        }
        return ((qe9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((qe9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((qe9) O0.getLayoutParams()).b();
    }

    public final View N0(int i, int i2) {
        int i3;
        int i4;
        F0();
        if (i2 <= i && i2 >= i) {
            return q(i);
        }
        if (this.q.d(q(i)) < this.q.j()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return !this.o ? this.c.a(i, i2, i3, i4) : this.d.a(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = yt7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(ij2 ij2Var, bf9 bf9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = pe9.G(q);
            if (G >= 0 && G < i3) {
                if (((qe9) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else {
                    if (this.q.d(q) < f && this.q.a(q) >= j) {
                        return q;
                    }
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // pe9
    public View Q(View view, int i, ij2 ij2Var, bf9 bf9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, bf9Var);
            j96 j96Var = this.p;
            j96Var.g = TLObject.FLAG_31;
            j96Var.a = false;
            G0(ij2Var, j96Var, bf9Var, true);
            boolean z = this.v;
            View N0 = E0 == -1 ? z ? N0(r() - 1, -1) : N0(0, r()) : z ? N0(0, r()) : N0(r() - 1, -1);
            View U0 = E0 == -1 ? U0() : T0();
            if (!U0.hasFocusable()) {
                return N0;
            }
            if (N0 != null) {
                return U0;
            }
        }
        return null;
    }

    public int Q0() {
        return 0;
    }

    public final int R0(int i, ij2 ij2Var, bf9 bf9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, ij2Var, bf9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, ij2 ij2Var, bf9 bf9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, ij2Var, bf9Var);
        int i3 = i + i2;
        if (!z || (j = i3 - this.q.j()) <= 0) {
            return i2;
        }
        this.q.p(-j);
        return i2 - j;
    }

    public final View T0() {
        return q(this.v ? 0 : r() - 1);
    }

    public final View U0() {
        return q(this.v ? r() - 1 : 0);
    }

    public int V0(bf9 bf9Var) {
        if (bf9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = gpc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(ij2 ij2Var, bf9 bf9Var, j96 j96Var, i96 i96Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = j96Var.c(ij2Var);
        if (c == null) {
            i96Var.b = true;
            return;
        }
        qe9 qe9Var = (qe9) c.getLayoutParams();
        List list = j96Var.k;
        boolean z = this.v;
        int i5 = j96Var.f;
        if (list == null) {
            if (z == (i5 == -1)) {
                a(-1, c, false);
            } else {
                a(0, c, false);
            }
        } else {
            if (z == (i5 == -1)) {
                a(-1, c, true);
            } else {
                a(0, c, true);
            }
        }
        O(c);
        i96Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = j96Var.f;
            i3 = j96Var.b;
            int i7 = i96Var.a;
            if (i6 == -1) {
                int i8 = i3 - i7;
                i = i3;
                i3 = i8;
            } else {
                i = i7 + i3;
            }
        } else {
            int E = E();
            int c2 = this.q.c(c) + E;
            int i9 = j96Var.f;
            int i10 = j96Var.b;
            int i11 = i96Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                i4 = i10;
                i3 = E;
                i = c2;
                i2 = i12;
            } else {
                int i13 = i10 + i11;
                i = c2;
                i2 = i10;
                i3 = E;
                i4 = i13;
            }
        }
        pe9.N(c, i2, i3, i4, i);
        if (qe9Var.a.j() || qe9Var.a.m()) {
            i96Var.c = true;
        }
        i96Var.d = c.hasFocusable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x028b, code lost:
    
        if (r3 < r4) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02ac  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // pe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(ij2 ij2Var, bf9 bf9Var) {
        View view;
        ij2 ij2Var2;
        View view2;
        View P0;
        l96 l96Var;
        int i;
        int d;
        l96 l96Var2;
        int i2;
        int i3;
        ?? r5;
        List list;
        int i4;
        int i5;
        int R0;
        int i6;
        View m;
        int d2;
        int i7;
        int i8;
        l96 l96Var3 = this;
        bf9 bf9Var2 = bf9Var;
        int i9 = -1;
        if (!(l96Var3.B == null && l96Var3.y == -1) && bf9Var2.b() == 0) {
            f0(ij2Var);
            return;
        }
        k96 k96Var = l96Var3.B;
        if (k96Var != null && (i8 = k96Var.a) >= 0) {
            l96Var3.y = i8;
        }
        l96Var3.F0();
        boolean z = false;
        l96Var3.p.a = false;
        l96Var3.e1();
        RecyclerView recyclerView = l96Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) l96Var3.a.d).contains(view)) {
            view = null;
        }
        h96 h96Var = l96Var3.C;
        if (h96Var.e && l96Var3.y == -1 && l96Var3.B == null) {
            if (view != null && (l96Var3.q.d(view) >= l96Var3.q.f() || l96Var3.q.a(view) <= l96Var3.q.j())) {
                h96Var.b(((qe9) view.getLayoutParams()).b(), view);
            }
            ij2Var2 = ij2Var;
            l96Var2 = l96Var3;
        } else {
            h96Var.c();
            h96Var.d = l96Var3.v ^ l96Var3.w;
            if (!bf9Var2.g && (i = l96Var3.y) != -1) {
                if (i < 0 || i >= bf9Var2.b()) {
                    l96Var3.y = -1;
                    l96Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = l96Var3.y;
                    h96Var.b = i10;
                    k96 k96Var2 = l96Var3.B;
                    if (k96Var2 != null && k96Var2.a >= 0) {
                        boolean z2 = k96Var2.c;
                        h96Var.d = z2;
                        vt2 vt2Var = l96Var3.q;
                        if (z2) {
                            h96Var.c = vt2Var.f() - l96Var3.B.b;
                        } else {
                            h96Var.c = vt2Var.j() + l96Var3.B.b;
                        }
                    } else if (l96Var3.A == Integer.MIN_VALUE) {
                        View m2 = l96Var3.m(i10);
                        if (m2 == null) {
                            if (l96Var3.r() > 0) {
                                h96Var.d = (l96Var3.y < pe9.G(l96Var3.q(0))) == l96Var3.z;
                            }
                            h96Var.a();
                        } else if (l96Var3.q.b(m2) > l96Var3.q.k()) {
                            h96Var.a();
                        } else {
                            int d3 = l96Var3.q.d(m2) - l96Var3.q.j();
                            vt2 vt2Var2 = l96Var3.q;
                            if (d3 < 0) {
                                h96Var.c = vt2Var2.j();
                                h96Var.d = false;
                            } else if (vt2Var2.f() - l96Var3.q.a(m2) < 0) {
                                h96Var.c = l96Var3.q.f();
                                h96Var.d = true;
                            } else {
                                boolean z3 = h96Var.d;
                                vt2 vt2Var3 = l96Var3.q;
                                if (z3) {
                                    int a = vt2Var3.a(m2);
                                    vt2 vt2Var4 = l96Var3.q;
                                    d = (Integer.MIN_VALUE == vt2Var4.a ? 0 : vt2Var4.k() - vt2Var4.a) + a;
                                } else {
                                    d = vt2Var3.d(m2);
                                }
                                h96Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = l96Var3.z;
                        h96Var.d = z4;
                        vt2 vt2Var5 = l96Var3.q;
                        if (z4) {
                            h96Var.c = vt2Var5.f() - l96Var3.A;
                        } else {
                            h96Var.c = vt2Var5.j() + l96Var3.A;
                        }
                    }
                    ij2Var2 = ij2Var;
                    l96Var = l96Var3;
                    h96Var.e = true;
                    l96Var2 = l96Var;
                }
            }
            if (l96Var3.r() != 0) {
                RecyclerView recyclerView2 = l96Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) l96Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    qe9 qe9Var = (qe9) view2.getLayoutParams();
                    if (!qe9Var.a.j() && qe9Var.b() >= 0 && qe9Var.b() < bf9Var2.b()) {
                        h96Var.b(((qe9) view2.getLayoutParams()).b(), view2);
                        ij2Var2 = ij2Var;
                        l96Var = l96Var3;
                        h96Var.e = true;
                        l96Var2 = l96Var;
                    }
                }
                if (l96Var3.s == l96Var3.w) {
                    boolean z5 = h96Var.d;
                    boolean z6 = l96Var3.v;
                    if (z5) {
                        P0 = z6 ? l96Var3.P0(ij2Var, bf9Var2, 0, l96Var3.r(), bf9Var2.b()) : P0(ij2Var, bf9Var, r() - 1, -1, bf9Var.b());
                        l96Var3 = this;
                        ij2Var2 = ij2Var;
                        bf9Var2 = bf9Var;
                    } else if (z6) {
                        l96 l96Var4 = this;
                        ij2Var2 = ij2Var;
                        bf9Var2 = bf9Var;
                        P0 = l96Var4.P0(ij2Var2, bf9Var2, r() - 1, -1, bf9Var.b());
                        l96Var3 = l96Var4;
                    } else {
                        l96 l96Var5 = this;
                        ij2Var2 = ij2Var;
                        bf9Var2 = bf9Var;
                        P0 = l96Var5.P0(ij2Var2, bf9Var2, 0, r(), bf9Var.b());
                        l96Var3 = l96Var5;
                    }
                    if (P0 != null) {
                        int b = ((qe9) P0.getLayoutParams()).b();
                        boolean z7 = h96Var.d;
                        vt2 vt2Var6 = h96Var.a;
                        if (z7) {
                            int a2 = vt2Var6.a(P0);
                            vt2 vt2Var7 = h96Var.a;
                            h96Var.c = (Integer.MIN_VALUE == vt2Var7.a ? 0 : vt2Var7.k() - vt2Var7.a) + a2;
                        } else {
                            h96Var.c = vt2Var6.d(P0);
                        }
                        h96Var.b = b;
                        l96Var = l96Var3;
                        if (!bf9Var2.g) {
                            boolean x0 = l96Var3.x0();
                            l96Var = l96Var3;
                            if (x0) {
                                if (l96Var3.q.d(P0) < l96Var3.q.f()) {
                                    int a3 = l96Var3.q.a(P0);
                                    int j = l96Var3.q.j();
                                    l96Var = l96Var3;
                                }
                                boolean z8 = h96Var.d;
                                vt2 vt2Var8 = l96Var3.q;
                                h96Var.c = z8 ? vt2Var8.f() : vt2Var8.j();
                                l96Var = l96Var3;
                            }
                        }
                        h96Var.e = true;
                        l96Var2 = l96Var;
                    }
                    h96Var.a();
                    h96Var.b = !l96Var3.w ? bf9Var2.b() - 1 : l96Var3.Q0();
                    l96Var = l96Var3;
                    h96Var.e = true;
                    l96Var2 = l96Var;
                }
            }
            ij2Var2 = ij2Var;
            h96Var.a();
            h96Var.b = !l96Var3.w ? bf9Var2.b() - 1 : l96Var3.Q0();
            l96Var = l96Var3;
            h96Var.e = true;
            l96Var2 = l96Var;
        }
        j96 j96Var = l96Var2.p;
        j96Var.f = j96Var.j >= 0 ? 1 : -1;
        int[] iArr = l96Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        l96Var2.y0(bf9Var2, iArr);
        int j2 = l96Var2.q.j() + Math.max(0, iArr[0]);
        int g = l96Var2.q.g() + Math.max(0, iArr[1]);
        if (bf9Var2.g && (i6 = l96Var2.y) != -1 && l96Var2.A != Integer.MIN_VALUE && (m = l96Var2.m(i6)) != null) {
            boolean z9 = l96Var2.z;
            vt2 vt2Var9 = l96Var2.q;
            if (z9) {
                i7 = vt2Var9.f() - l96Var2.q.a(m);
                d2 = l96Var2.A;
            } else {
                d2 = vt2Var9.d(m) - l96Var2.q.j();
                i7 = l96Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = h96Var.d;
        boolean z11 = l96Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        l96Var2.Z0(ij2Var2, bf9Var2, h96Var, i9);
        for (int r = l96Var2.r() - 1; r >= 0; r--) {
            View q = l96Var2.q(r);
            ef9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || l96Var2.b.x.b) {
                    l96Var2.q(r);
                    l96Var2.a.A(r);
                    ij2Var2.j(q);
                    l96Var2.b.f.p(V);
                } else {
                    l96Var2.i0(r);
                    ij2Var2.i(V);
                }
            }
        }
        l96Var2.p.l = l96Var2.q.h() == 0 && l96Var2.q.e() == 0;
        l96Var2.p.getClass();
        l96Var2.p.i = 0;
        boolean z12 = h96Var.d;
        int i12 = h96Var.b;
        if (z12) {
            l96Var2.n1(i12, h96Var.c);
            j96 j96Var2 = l96Var2.p;
            j96Var2.h = j2;
            l96Var2.G0(ij2Var2, j96Var2, bf9Var2, false);
            j96 j96Var3 = l96Var2.p;
            i3 = j96Var3.b;
            int i13 = j96Var3.d;
            int i14 = j96Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            l96Var2.m1(h96Var.b, h96Var.c);
            j96 j96Var4 = l96Var2.p;
            j96Var4.h = g;
            j96Var4.d += j96Var4.e;
            l96Var2.G0(ij2Var2, j96Var4, bf9Var2, false);
            j96 j96Var5 = l96Var2.p;
            i2 = j96Var5.b;
            int i15 = j96Var5.c;
            if (i15 > 0) {
                l96Var2.n1(i13, i3);
                j96 j96Var6 = l96Var2.p;
                j96Var6.h = i15;
                l96Var2.G0(ij2Var2, j96Var6, bf9Var2, false);
                i3 = l96Var2.p.b;
            }
        } else {
            l96Var2.m1(i12, h96Var.c);
            j96 j96Var7 = l96Var2.p;
            j96Var7.h = g;
            l96Var2.G0(ij2Var2, j96Var7, bf9Var2, false);
            j96 j96Var8 = l96Var2.p;
            i2 = j96Var8.b;
            int i16 = j96Var8.d;
            int i17 = j96Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            l96Var2.n1(h96Var.b, h96Var.c);
            j96 j96Var9 = l96Var2.p;
            j96Var9.h = j2;
            j96Var9.d += j96Var9.e;
            l96Var2.G0(ij2Var2, j96Var9, bf9Var2, false);
            j96 j96Var10 = l96Var2.p;
            i3 = j96Var10.b;
            int i18 = j96Var10.c;
            if (i18 > 0) {
                l96Var2.m1(i16, i2);
                j96 j96Var11 = l96Var2.p;
                j96Var11.h = i18;
                l96Var2.G0(ij2Var2, j96Var11, bf9Var2, false);
                i2 = l96Var2.p.b;
            }
        }
        if (l96Var2.r() > 0) {
            if (l96Var2.v ^ l96Var2.w) {
                int R02 = l96Var2.R0(i2, ij2Var2, bf9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = l96Var2.S0(i4, ij2Var2, bf9Var2, false);
            } else {
                int S0 = l96Var2.S0(i3, ij2Var2, bf9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = l96Var2.R0(i5, ij2Var2, bf9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (bf9Var2.k && l96Var2.r() != 0 && !bf9Var2.g && l96Var2.x0()) {
            List list2 = (List) ij2Var2.f;
            int size = list2.size();
            int G = pe9.G(l96Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                ef9 ef9Var = (ef9) list2.get(i19);
                boolean j3 = ef9Var.j();
                View view3 = ef9Var.a;
                if (!j3) {
                    boolean z13 = ef9Var.c() < G ? true : z;
                    boolean z14 = l96Var2.v;
                    vt2 vt2Var10 = l96Var2.q;
                    if (z13 != z14) {
                        i20 += vt2Var10.b(view3);
                    } else {
                        i21 += vt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            l96Var2.p.k = list2;
            if (i20 > 0) {
                l96Var2.n1(pe9.G(l96Var2.U0()), i3);
                j96 j96Var12 = l96Var2.p;
                j96Var12.h = i20;
                r5 = 0;
                j96Var12.c = 0;
                j96Var12.a(null);
                l96Var2.G0(ij2Var2, l96Var2.p, bf9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                l96Var2.m1(pe9.G(l96Var2.T0()), i2);
                j96 j96Var13 = l96Var2.p;
                j96Var13.h = i21;
                j96Var13.c = r5;
                list = null;
                j96Var13.a(null);
                l96Var2.G0(ij2Var2, l96Var2.p, bf9Var2, r5);
            } else {
                list = null;
            }
            l96Var2.p.k = list;
        }
        if (bf9Var2.g) {
            h96Var.c();
        } else {
            vt2 vt2Var11 = l96Var2.q;
            vt2Var11.a = vt2Var11.k();
        }
        l96Var2.s = l96Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = pe9.G(view);
        int G2 = pe9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        vt2 vt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, vt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, vt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, vt2Var.d(view2));
        } else {
            g1(G2, vt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // pe9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // pe9
    public void b0(bf9 bf9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(ij2 ij2Var, j96 j96Var) {
        ef9 U;
        ef9 U2;
        if (!j96Var.a || j96Var.l) {
            return;
        }
        int i = j96Var.g;
        int i2 = j96Var.i;
        if (j96Var.f != -1) {
            d1(ij2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(ij2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(ij2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(ij2 ij2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, ij2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, ij2Var);
                }
            }
        }
    }

    @Override // pe9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // pe9
    public final k96 d0() {
        k96 k96Var = this.B;
        if (k96Var != null) {
            k96 k96Var2 = new k96();
            k96Var2.a = k96Var.a;
            k96Var2.b = k96Var.b;
            k96Var2.c = k96Var.c;
            return k96Var2;
        }
        k96 k96Var3 = new k96();
        if (r() <= 0) {
            k96Var3.a = -1;
            return k96Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        k96Var3.c = z;
        if (z) {
            View T0 = T0();
            k96Var3.b = this.q.f() - this.q.a(T0);
            k96Var3.a = ((qe9) T0.getLayoutParams()).b();
            return k96Var3;
        }
        View U0 = U0();
        k96Var3.a = pe9.G(U0);
        k96Var3.b = this.q.d(U0) - this.q.j();
        return k96Var3;
    }

    public void d1(ij2 ij2Var, int i, int i2) {
        ef9 U;
        ef9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(ij2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(ij2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // pe9
    public boolean e() {
        return !this.u && this.o;
    }

    public final void e1() {
        if (this.o || !X0()) {
            this.v = this.t;
        } else {
            this.v = !this.t;
        }
    }

    public final int f1(int i, ij2 ij2Var, bf9 bf9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, bf9Var);
        j96 j96Var = this.p;
        int G0 = G0(ij2Var, j96Var, bf9Var, false) + j96Var.g;
        if (G0 < 0) {
            return 0;
        }
        if (abs > G0) {
            i = i2 * G0;
        }
        this.q.p(-i);
        this.p.j = i;
        return i;
    }

    public void g1(int i, int i2) {
        h1(i, i2, this.v);
    }

    @Override // pe9
    public int h(bf9 bf9Var) {
        return B0(bf9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        k96 k96Var = this.B;
        if (k96Var != null) {
            k96Var.a = -1;
        }
        k0();
    }

    @Override // pe9
    public int i(bf9 bf9Var) {
        return C0(bf9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        t08 t08Var;
        if (i != 0 && i != 1) {
            eg6.i(to9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                t08Var = new t08(this, (byte) 0);
            } else {
                if (i != 1) {
                    eg6.i("invalid orientation");
                    return;
                }
                t08Var = new t08(this, (byte) 1);
            }
            this.q = t08Var;
            this.C.a = t08Var;
            this.o = i;
            k0();
        }
    }

    @Override // pe9
    public int j(bf9 bf9Var) {
        return A0(bf9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // pe9
    public int k(bf9 bf9Var) {
        return B0(bf9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // pe9
    public int l(bf9 bf9Var) {
        return C0(bf9Var);
    }

    @Override // pe9
    public int l0(int i, ij2 ij2Var, bf9 bf9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, ij2Var, bf9Var);
    }

    public final void l1(int i, int i2, boolean z, bf9 bf9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(bf9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        j96 j96Var = this.p;
        int i3 = z2 ? max2 : max;
        j96Var.h = i3;
        if (!z2) {
            max = max2;
        }
        j96Var.i = max;
        if (z2) {
            j96Var.h = this.q.g() + i3;
            View T0 = T0();
            j96 j96Var2 = this.p;
            j96Var2.e = this.v ? -1 : 1;
            int G = pe9.G(T0);
            j96 j96Var3 = this.p;
            j96Var2.d = G + j96Var3.e;
            j96Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            j96 j96Var4 = this.p;
            j96Var4.h = this.q.j() + j96Var4.h;
            j96 j96Var5 = this.p;
            j96Var5.e = this.v ? 1 : -1;
            int G2 = pe9.G(U0);
            j96 j96Var6 = this.p;
            j96Var5.d = G2 + j96Var6.e;
            j96Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        j96 j96Var7 = this.p;
        j96Var7.c = i2;
        if (z) {
            j96Var7.c = i2 - j;
        }
        j96Var7.g = j;
    }

    @Override // pe9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        k96 k96Var = this.B;
        if (k96Var != null) {
            k96Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        j96 j96Var = this.p;
        j96Var.e = this.v ? -1 : 1;
        j96Var.d = i;
        j96Var.f = 1;
        j96Var.b = i2;
        j96Var.g = TLObject.FLAG_31;
    }

    @Override // pe9
    public int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        if (this.o) {
            return f1(i, ij2Var, bf9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        j96 j96Var = this.p;
        j96Var.d = i;
        j96Var.e = this.v ? 1 : -1;
        j96Var.f = -1;
        j96Var.b = i2;
        j96Var.g = TLObject.FLAG_31;
    }

    @Override // pe9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(bf9 bf9Var, int[] iArr) {
        int i;
        int V0 = V0(bf9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(bf9 bf9Var, j96 j96Var, io ioVar) {
        int i = j96Var.d;
        if (i < 0 || i >= bf9Var.b()) {
            return;
        }
        ioVar.b(i, Math.max(0, j96Var.g));
    }

    public l96() {
        this(1, false);
    }

    public void Z0(ij2 ij2Var, bf9 bf9Var, h96 h96Var, int i) {
    }
}
