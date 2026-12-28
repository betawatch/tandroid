// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class tb6 extends vf9 {
    public int A;
    public sb6 B;
    public final pb6 C;
    public final qb6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public rb6 p;
    public xt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public tb6(int i, boolean z) {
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
        pb6 pb6Var = new pb6();
        pb6Var.c();
        this.C = pb6Var;
        this.D = new qb6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(hg9 hg9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        xt2 xt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || hg9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((wf9) J0.getLayoutParams()).a() - ((wf9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(xt2Var.k(), xt2Var.a(I0) - xt2Var.d(J0));
    }

    public final int B0(hg9 hg9Var) {
        if (r() != 0) {
            F0();
            xt2 xt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && hg9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (hg9Var.b() - Math.max(((wf9) J0.getLayoutParams()).a(), ((wf9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((wf9) J0.getLayoutParams()).a(), ((wf9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(xt2Var.a(I0) - xt2Var.d(J0)) / (Math.abs(((wf9) J0.getLayoutParams()).a() - ((wf9) I0.getLayoutParams()).a()) + 1))) + (xt2Var.j() - xt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(hg9 hg9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        xt2 xt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || hg9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return hg9Var.b();
        }
        return (int) (((xt2Var.a(I0) - xt2Var.d(J0)) / (Math.abs(((wf9) J0.getLayoutParams()).a() - ((wf9) I0.getLayoutParams()).a()) + 1)) * hg9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < vf9.G(q(0))) != this.v ? -1 : 1;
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
            rb6 rb6Var = new rb6();
            rb6Var.a = true;
            rb6Var.h = 0;
            rb6Var.i = 0;
            rb6Var.k = null;
            this.p = rb6Var;
        }
    }

    public final int G0(ij2 ij2Var, rb6 rb6Var, hg9 hg9Var, boolean z) {
        int i = rb6Var.c;
        int i2 = rb6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                rb6Var.g = i2 + i;
            }
            b1(ij2Var, rb6Var);
        }
        int i3 = rb6Var.c + rb6Var.h;
        while (true) {
            if ((!rb6Var.l && i3 <= 0) || !rb6Var.b(hg9Var)) {
                break;
            }
            qb6 qb6Var = this.D;
            qb6Var.a = 0;
            qb6Var.b = false;
            qb6Var.c = false;
            qb6Var.d = false;
            Y0(ij2Var, hg9Var, rb6Var, qb6Var);
            if (!qb6Var.b) {
                int i4 = rb6Var.b;
                int i5 = qb6Var.a;
                rb6Var.b = (rb6Var.f * i5) + i4;
                if (!qb6Var.c || rb6Var.k != null || !hg9Var.g) {
                    rb6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = rb6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    rb6Var.g = i7;
                    int i8 = rb6Var.c;
                    if (i8 < 0) {
                        rb6Var.g = i7 + i8;
                    }
                    b1(ij2Var, rb6Var);
                }
                if (z && qb6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - rb6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((wf9) O0.getLayoutParams()).a();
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
        return ((wf9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((wf9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((wf9) O0.getLayoutParams()).a();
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
        return !this.o ? this.c.c(i, i2, i3, i4) : this.d.c(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = yv7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.c(i, i2, i4, i3) : this.d.c(i, i2, i4, i3);
    }

    public View P0(ij2 ij2Var, hg9 hg9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = vf9.G(q);
            if (G >= 0 && G < i3) {
                if (((wf9) q.getLayoutParams()).a.j()) {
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

    @Override // vf9
    public View Q(View view, int i, ij2 ij2Var, hg9 hg9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, hg9Var);
            rb6 rb6Var = this.p;
            rb6Var.g = TLObject.FLAG_31;
            rb6Var.a = false;
            G0(ij2Var, rb6Var, hg9Var, true);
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

    public final int R0(int i, ij2 ij2Var, hg9 hg9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, ij2Var, hg9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, ij2 ij2Var, hg9 hg9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, ij2Var, hg9Var);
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

    public int V0(hg9 hg9Var) {
        if (hg9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = fef.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(ij2 ij2Var, hg9 hg9Var, rb6 rb6Var, qb6 qb6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = rb6Var.c(ij2Var);
        if (c == null) {
            qb6Var.b = true;
            return;
        }
        wf9 wf9Var = (wf9) c.getLayoutParams();
        List list = rb6Var.k;
        boolean z = this.v;
        int i5 = rb6Var.f;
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
        qb6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = rb6Var.f;
            i3 = rb6Var.b;
            int i7 = qb6Var.a;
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
            int i9 = rb6Var.f;
            int i10 = rb6Var.b;
            int i11 = qb6Var.a;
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
        vf9.N(c, i2, i3, i4, i);
        if (wf9Var.a.j() || wf9Var.a.m()) {
            qb6Var.c = true;
        }
        qb6Var.d = c.hasFocusable();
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
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(ij2 ij2Var, hg9 hg9Var) {
        View view;
        ij2 ij2Var2;
        View view2;
        View P0;
        tb6 tb6Var;
        int i;
        int d;
        tb6 tb6Var2;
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
        tb6 tb6Var3 = this;
        hg9 hg9Var2 = hg9Var;
        int i9 = -1;
        if (!(tb6Var3.B == null && tb6Var3.y == -1) && hg9Var2.b() == 0) {
            f0(ij2Var);
            return;
        }
        sb6 sb6Var = tb6Var3.B;
        if (sb6Var != null && (i8 = sb6Var.a) >= 0) {
            tb6Var3.y = i8;
        }
        tb6Var3.F0();
        boolean z = false;
        tb6Var3.p.a = false;
        tb6Var3.e1();
        RecyclerView recyclerView = tb6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) tb6Var3.a.d).contains(view)) {
            view = null;
        }
        pb6 pb6Var = tb6Var3.C;
        if (pb6Var.e && tb6Var3.y == -1 && tb6Var3.B == null) {
            if (view != null && (tb6Var3.q.d(view) >= tb6Var3.q.f() || tb6Var3.q.a(view) <= tb6Var3.q.j())) {
                pb6Var.b(((wf9) view.getLayoutParams()).a(), view);
            }
            ij2Var2 = ij2Var;
            tb6Var2 = tb6Var3;
        } else {
            pb6Var.c();
            pb6Var.d = tb6Var3.v ^ tb6Var3.w;
            if (!hg9Var2.g && (i = tb6Var3.y) != -1) {
                if (i < 0 || i >= hg9Var2.b()) {
                    tb6Var3.y = -1;
                    tb6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = tb6Var3.y;
                    pb6Var.b = i10;
                    sb6 sb6Var2 = tb6Var3.B;
                    if (sb6Var2 != null && sb6Var2.a >= 0) {
                        boolean z2 = sb6Var2.c;
                        pb6Var.d = z2;
                        xt2 xt2Var = tb6Var3.q;
                        if (z2) {
                            pb6Var.c = xt2Var.f() - tb6Var3.B.b;
                        } else {
                            pb6Var.c = xt2Var.j() + tb6Var3.B.b;
                        }
                    } else if (tb6Var3.A == Integer.MIN_VALUE) {
                        View m2 = tb6Var3.m(i10);
                        if (m2 == null) {
                            if (tb6Var3.r() > 0) {
                                pb6Var.d = (tb6Var3.y < vf9.G(tb6Var3.q(0))) == tb6Var3.z;
                            }
                            pb6Var.a();
                        } else if (tb6Var3.q.b(m2) > tb6Var3.q.k()) {
                            pb6Var.a();
                        } else {
                            int d3 = tb6Var3.q.d(m2) - tb6Var3.q.j();
                            xt2 xt2Var2 = tb6Var3.q;
                            if (d3 < 0) {
                                pb6Var.c = xt2Var2.j();
                                pb6Var.d = false;
                            } else if (xt2Var2.f() - tb6Var3.q.a(m2) < 0) {
                                pb6Var.c = tb6Var3.q.f();
                                pb6Var.d = true;
                            } else {
                                boolean z3 = pb6Var.d;
                                xt2 xt2Var3 = tb6Var3.q;
                                if (z3) {
                                    int a = xt2Var3.a(m2);
                                    xt2 xt2Var4 = tb6Var3.q;
                                    d = (Integer.MIN_VALUE == xt2Var4.a ? 0 : xt2Var4.k() - xt2Var4.a) + a;
                                } else {
                                    d = xt2Var3.d(m2);
                                }
                                pb6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = tb6Var3.z;
                        pb6Var.d = z4;
                        xt2 xt2Var5 = tb6Var3.q;
                        if (z4) {
                            pb6Var.c = xt2Var5.f() - tb6Var3.A;
                        } else {
                            pb6Var.c = xt2Var5.j() + tb6Var3.A;
                        }
                    }
                    ij2Var2 = ij2Var;
                    tb6Var = tb6Var3;
                    pb6Var.e = true;
                    tb6Var2 = tb6Var;
                }
            }
            if (tb6Var3.r() != 0) {
                RecyclerView recyclerView2 = tb6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) tb6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    wf9 wf9Var = (wf9) view2.getLayoutParams();
                    if (!wf9Var.a.j() && wf9Var.a() >= 0 && wf9Var.a() < hg9Var2.b()) {
                        pb6Var.b(((wf9) view2.getLayoutParams()).a(), view2);
                        ij2Var2 = ij2Var;
                        tb6Var = tb6Var3;
                        pb6Var.e = true;
                        tb6Var2 = tb6Var;
                    }
                }
                if (tb6Var3.s == tb6Var3.w) {
                    boolean z5 = pb6Var.d;
                    boolean z6 = tb6Var3.v;
                    if (z5) {
                        P0 = z6 ? tb6Var3.P0(ij2Var, hg9Var2, 0, tb6Var3.r(), hg9Var2.b()) : P0(ij2Var, hg9Var, r() - 1, -1, hg9Var.b());
                        tb6Var3 = this;
                        ij2Var2 = ij2Var;
                        hg9Var2 = hg9Var;
                    } else if (z6) {
                        tb6 tb6Var4 = this;
                        ij2Var2 = ij2Var;
                        hg9Var2 = hg9Var;
                        P0 = tb6Var4.P0(ij2Var2, hg9Var2, r() - 1, -1, hg9Var.b());
                        tb6Var3 = tb6Var4;
                    } else {
                        tb6 tb6Var5 = this;
                        ij2Var2 = ij2Var;
                        hg9Var2 = hg9Var;
                        P0 = tb6Var5.P0(ij2Var2, hg9Var2, 0, r(), hg9Var.b());
                        tb6Var3 = tb6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((wf9) P0.getLayoutParams()).a();
                        boolean z7 = pb6Var.d;
                        xt2 xt2Var6 = pb6Var.a;
                        if (z7) {
                            int a3 = xt2Var6.a(P0);
                            xt2 xt2Var7 = pb6Var.a;
                            pb6Var.c = (Integer.MIN_VALUE == xt2Var7.a ? 0 : xt2Var7.k() - xt2Var7.a) + a3;
                        } else {
                            pb6Var.c = xt2Var6.d(P0);
                        }
                        pb6Var.b = a2;
                        tb6Var = tb6Var3;
                        if (!hg9Var2.g) {
                            boolean x0 = tb6Var3.x0();
                            tb6Var = tb6Var3;
                            if (x0) {
                                if (tb6Var3.q.d(P0) < tb6Var3.q.f()) {
                                    int a4 = tb6Var3.q.a(P0);
                                    int j = tb6Var3.q.j();
                                    tb6Var = tb6Var3;
                                }
                                boolean z8 = pb6Var.d;
                                xt2 xt2Var8 = tb6Var3.q;
                                pb6Var.c = z8 ? xt2Var8.f() : xt2Var8.j();
                                tb6Var = tb6Var3;
                            }
                        }
                        pb6Var.e = true;
                        tb6Var2 = tb6Var;
                    }
                    pb6Var.a();
                    pb6Var.b = !tb6Var3.w ? hg9Var2.b() - 1 : tb6Var3.Q0();
                    tb6Var = tb6Var3;
                    pb6Var.e = true;
                    tb6Var2 = tb6Var;
                }
            }
            ij2Var2 = ij2Var;
            pb6Var.a();
            pb6Var.b = !tb6Var3.w ? hg9Var2.b() - 1 : tb6Var3.Q0();
            tb6Var = tb6Var3;
            pb6Var.e = true;
            tb6Var2 = tb6Var;
        }
        rb6 rb6Var = tb6Var2.p;
        rb6Var.f = rb6Var.j >= 0 ? 1 : -1;
        int[] iArr = tb6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        tb6Var2.y0(hg9Var2, iArr);
        int j2 = tb6Var2.q.j() + Math.max(0, iArr[0]);
        int g = tb6Var2.q.g() + Math.max(0, iArr[1]);
        if (hg9Var2.g && (i6 = tb6Var2.y) != -1 && tb6Var2.A != Integer.MIN_VALUE && (m = tb6Var2.m(i6)) != null) {
            boolean z9 = tb6Var2.z;
            xt2 xt2Var9 = tb6Var2.q;
            if (z9) {
                i7 = xt2Var9.f() - tb6Var2.q.a(m);
                d2 = tb6Var2.A;
            } else {
                d2 = xt2Var9.d(m) - tb6Var2.q.j();
                i7 = tb6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = pb6Var.d;
        boolean z11 = tb6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        tb6Var2.Z0(ij2Var2, hg9Var2, pb6Var, i9);
        for (int r = tb6Var2.r() - 1; r >= 0; r--) {
            View q = tb6Var2.q(r);
            kg9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || tb6Var2.b.x.b) {
                    tb6Var2.q(r);
                    tb6Var2.a.y(r);
                    ij2Var2.j(q);
                    tb6Var2.b.f.K0(X);
                } else {
                    tb6Var2.i0(r);
                    ij2Var2.i(X);
                }
            }
        }
        tb6Var2.p.l = tb6Var2.q.h() == 0 && tb6Var2.q.e() == 0;
        tb6Var2.p.getClass();
        tb6Var2.p.i = 0;
        boolean z12 = pb6Var.d;
        int i12 = pb6Var.b;
        if (z12) {
            tb6Var2.n1(i12, pb6Var.c);
            rb6 rb6Var2 = tb6Var2.p;
            rb6Var2.h = j2;
            tb6Var2.G0(ij2Var2, rb6Var2, hg9Var2, false);
            rb6 rb6Var3 = tb6Var2.p;
            i3 = rb6Var3.b;
            int i13 = rb6Var3.d;
            int i14 = rb6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            tb6Var2.m1(pb6Var.b, pb6Var.c);
            rb6 rb6Var4 = tb6Var2.p;
            rb6Var4.h = g;
            rb6Var4.d += rb6Var4.e;
            tb6Var2.G0(ij2Var2, rb6Var4, hg9Var2, false);
            rb6 rb6Var5 = tb6Var2.p;
            i2 = rb6Var5.b;
            int i15 = rb6Var5.c;
            if (i15 > 0) {
                tb6Var2.n1(i13, i3);
                rb6 rb6Var6 = tb6Var2.p;
                rb6Var6.h = i15;
                tb6Var2.G0(ij2Var2, rb6Var6, hg9Var2, false);
                i3 = tb6Var2.p.b;
            }
        } else {
            tb6Var2.m1(i12, pb6Var.c);
            rb6 rb6Var7 = tb6Var2.p;
            rb6Var7.h = g;
            tb6Var2.G0(ij2Var2, rb6Var7, hg9Var2, false);
            rb6 rb6Var8 = tb6Var2.p;
            i2 = rb6Var8.b;
            int i16 = rb6Var8.d;
            int i17 = rb6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            tb6Var2.n1(pb6Var.b, pb6Var.c);
            rb6 rb6Var9 = tb6Var2.p;
            rb6Var9.h = j2;
            rb6Var9.d += rb6Var9.e;
            tb6Var2.G0(ij2Var2, rb6Var9, hg9Var2, false);
            rb6 rb6Var10 = tb6Var2.p;
            i3 = rb6Var10.b;
            int i18 = rb6Var10.c;
            if (i18 > 0) {
                tb6Var2.m1(i16, i2);
                rb6 rb6Var11 = tb6Var2.p;
                rb6Var11.h = i18;
                tb6Var2.G0(ij2Var2, rb6Var11, hg9Var2, false);
                i2 = tb6Var2.p.b;
            }
        }
        if (tb6Var2.r() > 0) {
            if (tb6Var2.v ^ tb6Var2.w) {
                int R02 = tb6Var2.R0(i2, ij2Var2, hg9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = tb6Var2.S0(i4, ij2Var2, hg9Var2, false);
            } else {
                int S0 = tb6Var2.S0(i3, ij2Var2, hg9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = tb6Var2.R0(i5, ij2Var2, hg9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (hg9Var2.k && tb6Var2.r() != 0 && !hg9Var2.g && tb6Var2.x0()) {
            List list2 = (List) ij2Var2.f;
            int size = list2.size();
            int G = vf9.G(tb6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                kg9 kg9Var = (kg9) list2.get(i19);
                boolean j3 = kg9Var.j();
                View view3 = kg9Var.a;
                if (!j3) {
                    boolean z13 = kg9Var.c() < G ? true : z;
                    boolean z14 = tb6Var2.v;
                    xt2 xt2Var10 = tb6Var2.q;
                    if (z13 != z14) {
                        i20 += xt2Var10.b(view3);
                    } else {
                        i21 += xt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            tb6Var2.p.k = list2;
            if (i20 > 0) {
                tb6Var2.n1(vf9.G(tb6Var2.U0()), i3);
                rb6 rb6Var12 = tb6Var2.p;
                rb6Var12.h = i20;
                r5 = 0;
                rb6Var12.c = 0;
                rb6Var12.a(null);
                tb6Var2.G0(ij2Var2, tb6Var2.p, hg9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                tb6Var2.m1(vf9.G(tb6Var2.T0()), i2);
                rb6 rb6Var13 = tb6Var2.p;
                rb6Var13.h = i21;
                rb6Var13.c = r5;
                list = null;
                rb6Var13.a(null);
                tb6Var2.G0(ij2Var2, tb6Var2.p, hg9Var2, r5);
            } else {
                list = null;
            }
            tb6Var2.p.k = list;
        }
        if (hg9Var2.g) {
            pb6Var.c();
        } else {
            xt2 xt2Var11 = tb6Var2.q;
            xt2Var11.a = xt2Var11.k();
        }
        tb6Var2.s = tb6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = vf9.G(view);
        int G2 = vf9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        xt2 xt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, xt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, xt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, xt2Var.d(view2));
        } else {
            g1(G2, xt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // vf9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // vf9
    public void b0(hg9 hg9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(ij2 ij2Var, rb6 rb6Var) {
        kg9 W;
        kg9 W2;
        if (!rb6Var.a || rb6Var.l) {
            return;
        }
        int i = rb6Var.g;
        int i2 = rb6Var.i;
        if (rb6Var.f != -1) {
            d1(ij2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(ij2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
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

    @Override // vf9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // vf9
    public final sb6 d0() {
        sb6 sb6Var = this.B;
        if (sb6Var != null) {
            sb6 sb6Var2 = new sb6();
            sb6Var2.a = sb6Var.a;
            sb6Var2.b = sb6Var.b;
            sb6Var2.c = sb6Var.c;
            return sb6Var2;
        }
        sb6 sb6Var3 = new sb6();
        if (r() <= 0) {
            sb6Var3.a = -1;
            return sb6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        sb6Var3.c = z;
        if (z) {
            View T0 = T0();
            sb6Var3.b = this.q.f() - this.q.a(T0);
            sb6Var3.a = ((wf9) T0.getLayoutParams()).a();
            return sb6Var3;
        }
        View U0 = U0();
        sb6Var3.a = vf9.G(U0);
        sb6Var3.b = this.q.d(U0) - this.q.j();
        return sb6Var3;
    }

    public void d1(ij2 ij2Var, int i, int i2) {
        kg9 W;
        kg9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(ij2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(ij2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // vf9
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

    public final int f1(int i, ij2 ij2Var, hg9 hg9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, hg9Var);
        rb6 rb6Var = this.p;
        int G0 = G0(ij2Var, rb6Var, hg9Var, false) + rb6Var.g;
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

    @Override // vf9
    public int h(hg9 hg9Var) {
        return B0(hg9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        sb6 sb6Var = this.B;
        if (sb6Var != null) {
            sb6Var.a = -1;
        }
        k0();
    }

    @Override // vf9
    public int i(hg9 hg9Var) {
        return C0(hg9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        b38 b38Var;
        if (i != 0 && i != 1) {
            ji6.l(emb.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                b38Var = new b38(this, (byte) 0);
            } else {
                if (i != 1) {
                    ji6.l("invalid orientation");
                    return;
                }
                b38Var = new b38(this, (byte) 1);
            }
            this.q = b38Var;
            this.C.a = b38Var;
            this.o = i;
            k0();
        }
    }

    @Override // vf9
    public int j(hg9 hg9Var) {
        return A0(hg9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // vf9
    public int k(hg9 hg9Var) {
        return B0(hg9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // vf9
    public int l(hg9 hg9Var) {
        return C0(hg9Var);
    }

    @Override // vf9
    public int l0(int i, ij2 ij2Var, hg9 hg9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, ij2Var, hg9Var);
    }

    public final void l1(int i, int i2, boolean z, hg9 hg9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(hg9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        rb6 rb6Var = this.p;
        int i3 = z2 ? max2 : max;
        rb6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        rb6Var.i = max;
        if (z2) {
            rb6Var.h = this.q.g() + i3;
            View T0 = T0();
            rb6 rb6Var2 = this.p;
            rb6Var2.e = this.v ? -1 : 1;
            int G = vf9.G(T0);
            rb6 rb6Var3 = this.p;
            rb6Var2.d = G + rb6Var3.e;
            rb6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            rb6 rb6Var4 = this.p;
            rb6Var4.h = this.q.j() + rb6Var4.h;
            rb6 rb6Var5 = this.p;
            rb6Var5.e = this.v ? 1 : -1;
            int G2 = vf9.G(U0);
            rb6 rb6Var6 = this.p;
            rb6Var5.d = G2 + rb6Var6.e;
            rb6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        rb6 rb6Var7 = this.p;
        rb6Var7.c = i2;
        if (z) {
            rb6Var7.c = i2 - j;
        }
        rb6Var7.g = j;
    }

    @Override // vf9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        sb6 sb6Var = this.B;
        if (sb6Var != null) {
            sb6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        rb6 rb6Var = this.p;
        rb6Var.e = this.v ? -1 : 1;
        rb6Var.d = i;
        rb6Var.f = 1;
        rb6Var.b = i2;
        rb6Var.g = TLObject.FLAG_31;
    }

    @Override // vf9
    public int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        if (this.o) {
            return f1(i, ij2Var, hg9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        rb6 rb6Var = this.p;
        rb6Var.d = i;
        rb6Var.e = this.v ? 1 : -1;
        rb6Var.f = -1;
        rb6Var.b = i2;
        rb6Var.g = TLObject.FLAG_31;
    }

    @Override // vf9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(hg9 hg9Var, int[] iArr) {
        int i;
        int V0 = V0(hg9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(hg9 hg9Var, rb6 rb6Var, cp cpVar) {
        int i = rb6Var.d;
        if (i < 0 || i >= hg9Var.b()) {
            return;
        }
        cpVar.b(i, Math.max(0, rb6Var.g));
    }

    public tb6() {
        this(1, false);
    }

    public void Z0(ij2 ij2Var, hg9 hg9Var, pb6 pb6Var, int i) {
    }
}
