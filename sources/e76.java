// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class e76 extends fb9 {
    public int A;
    public d76 B;
    public final a76 C;
    public final b76 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public c76 p;
    public fs2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public e76(int i, boolean z) {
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
        a76 a76Var = new a76();
        a76Var.c();
        this.C = a76Var;
        this.D = new b76();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(rb9 rb9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        fs2 fs2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || rb9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(fs2Var.k(), fs2Var.a(I0) - fs2Var.d(J0));
    }

    public final int B0(rb9 rb9Var) {
        if (r() != 0) {
            F0();
            fs2 fs2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && rb9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (rb9Var.b() - Math.max(((gb9) J0.getLayoutParams()).b(), ((gb9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((gb9) J0.getLayoutParams()).b(), ((gb9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(fs2Var.a(I0) - fs2Var.d(J0)) / (Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1))) + (fs2Var.j() - fs2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(rb9 rb9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        fs2 fs2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || rb9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return rb9Var.b();
        }
        return (int) (((fs2Var.a(I0) - fs2Var.d(J0)) / (Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1)) * rb9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < fb9.G(q(0))) != this.v ? -1 : 1;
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
            c76 c76Var = new c76();
            c76Var.a = true;
            c76Var.h = 0;
            c76Var.i = 0;
            c76Var.k = null;
            this.p = c76Var;
        }
    }

    public final int G0(xh2 xh2Var, c76 c76Var, rb9 rb9Var, boolean z) {
        int i = c76Var.c;
        int i2 = c76Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c76Var.g = i2 + i;
            }
            b1(xh2Var, c76Var);
        }
        int i3 = c76Var.c + c76Var.h;
        while (true) {
            if ((!c76Var.l && i3 <= 0) || !c76Var.b(rb9Var)) {
                break;
            }
            b76 b76Var = this.D;
            b76Var.a = 0;
            b76Var.b = false;
            b76Var.c = false;
            b76Var.d = false;
            Y0(xh2Var, rb9Var, c76Var, b76Var);
            if (!b76Var.b) {
                int i4 = c76Var.b;
                int i5 = b76Var.a;
                c76Var.b = (c76Var.f * i5) + i4;
                if (!b76Var.c || c76Var.k != null || !rb9Var.g) {
                    c76Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = c76Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    c76Var.g = i7;
                    int i8 = c76Var.c;
                    if (i8 < 0) {
                        c76Var.g = i7 + i8;
                    }
                    b1(xh2Var, c76Var);
                }
                if (z && b76Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - c76Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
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
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.w(i, i2, i3, i4) : this.d.w(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = lq7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.w(i, i2, i4, i3) : this.d.w(i, i2, i4, i3);
    }

    public View P0(xh2 xh2Var, rb9 rb9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = fb9.G(q);
            if (G >= 0 && G < i3) {
                if (((gb9) q.getLayoutParams()).a.j()) {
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

    @Override // fb9
    public View Q(View view, int i, xh2 xh2Var, rb9 rb9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, rb9Var);
            c76 c76Var = this.p;
            c76Var.g = TLObject.FLAG_31;
            c76Var.a = false;
            G0(xh2Var, c76Var, rb9Var, true);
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

    public final int R0(int i, xh2 xh2Var, rb9 rb9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, xh2Var, rb9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, xh2 xh2Var, rb9 rb9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, xh2Var, rb9Var);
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

    public int V0(rb9 rb9Var) {
        if (rb9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = hlc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(xh2 xh2Var, rb9 rb9Var, c76 c76Var, b76 b76Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = c76Var.c(xh2Var);
        if (c == null) {
            b76Var.b = true;
            return;
        }
        gb9 gb9Var = (gb9) c.getLayoutParams();
        List list = c76Var.k;
        boolean z = this.v;
        int i5 = c76Var.f;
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
        b76Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = c76Var.f;
            i3 = c76Var.b;
            int i7 = b76Var.a;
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
            int i9 = c76Var.f;
            int i10 = c76Var.b;
            int i11 = b76Var.a;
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
        fb9.N(c, i2, i3, i4, i);
        if (gb9Var.a.j() || gb9Var.a.m()) {
            b76Var.c = true;
        }
        b76Var.d = c.hasFocusable();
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
    @Override // fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(xh2 xh2Var, rb9 rb9Var) {
        View view;
        xh2 xh2Var2;
        View view2;
        View P0;
        e76 e76Var;
        int i;
        int d;
        e76 e76Var2;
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
        e76 e76Var3 = this;
        rb9 rb9Var2 = rb9Var;
        int i9 = -1;
        if (!(e76Var3.B == null && e76Var3.y == -1) && rb9Var2.b() == 0) {
            f0(xh2Var);
            return;
        }
        d76 d76Var = e76Var3.B;
        if (d76Var != null && (i8 = d76Var.a) >= 0) {
            e76Var3.y = i8;
        }
        e76Var3.F0();
        boolean z = false;
        e76Var3.p.a = false;
        e76Var3.e1();
        RecyclerView recyclerView = e76Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) e76Var3.a.d).contains(view)) {
            view = null;
        }
        a76 a76Var = e76Var3.C;
        if (a76Var.e && e76Var3.y == -1 && e76Var3.B == null) {
            if (view != null && (e76Var3.q.d(view) >= e76Var3.q.f() || e76Var3.q.a(view) <= e76Var3.q.j())) {
                a76Var.b(((gb9) view.getLayoutParams()).b(), view);
            }
            xh2Var2 = xh2Var;
            e76Var2 = e76Var3;
        } else {
            a76Var.c();
            a76Var.d = e76Var3.v ^ e76Var3.w;
            if (!rb9Var2.g && (i = e76Var3.y) != -1) {
                if (i < 0 || i >= rb9Var2.b()) {
                    e76Var3.y = -1;
                    e76Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = e76Var3.y;
                    a76Var.b = i10;
                    d76 d76Var2 = e76Var3.B;
                    if (d76Var2 != null && d76Var2.a >= 0) {
                        boolean z2 = d76Var2.c;
                        a76Var.d = z2;
                        fs2 fs2Var = e76Var3.q;
                        if (z2) {
                            a76Var.c = fs2Var.f() - e76Var3.B.b;
                        } else {
                            a76Var.c = fs2Var.j() + e76Var3.B.b;
                        }
                    } else if (e76Var3.A == Integer.MIN_VALUE) {
                        View m2 = e76Var3.m(i10);
                        if (m2 == null) {
                            if (e76Var3.r() > 0) {
                                a76Var.d = (e76Var3.y < fb9.G(e76Var3.q(0))) == e76Var3.z;
                            }
                            a76Var.a();
                        } else if (e76Var3.q.b(m2) > e76Var3.q.k()) {
                            a76Var.a();
                        } else {
                            int d3 = e76Var3.q.d(m2) - e76Var3.q.j();
                            fs2 fs2Var2 = e76Var3.q;
                            if (d3 < 0) {
                                a76Var.c = fs2Var2.j();
                                a76Var.d = false;
                            } else if (fs2Var2.f() - e76Var3.q.a(m2) < 0) {
                                a76Var.c = e76Var3.q.f();
                                a76Var.d = true;
                            } else {
                                boolean z3 = a76Var.d;
                                fs2 fs2Var3 = e76Var3.q;
                                if (z3) {
                                    int a = fs2Var3.a(m2);
                                    fs2 fs2Var4 = e76Var3.q;
                                    d = (Integer.MIN_VALUE == fs2Var4.a ? 0 : fs2Var4.k() - fs2Var4.a) + a;
                                } else {
                                    d = fs2Var3.d(m2);
                                }
                                a76Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = e76Var3.z;
                        a76Var.d = z4;
                        fs2 fs2Var5 = e76Var3.q;
                        if (z4) {
                            a76Var.c = fs2Var5.f() - e76Var3.A;
                        } else {
                            a76Var.c = fs2Var5.j() + e76Var3.A;
                        }
                    }
                    xh2Var2 = xh2Var;
                    e76Var = e76Var3;
                    a76Var.e = true;
                    e76Var2 = e76Var;
                }
            }
            if (e76Var3.r() != 0) {
                RecyclerView recyclerView2 = e76Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) e76Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    gb9 gb9Var = (gb9) view2.getLayoutParams();
                    if (!gb9Var.a.j() && gb9Var.b() >= 0 && gb9Var.b() < rb9Var2.b()) {
                        a76Var.b(((gb9) view2.getLayoutParams()).b(), view2);
                        xh2Var2 = xh2Var;
                        e76Var = e76Var3;
                        a76Var.e = true;
                        e76Var2 = e76Var;
                    }
                }
                if (e76Var3.s == e76Var3.w) {
                    boolean z5 = a76Var.d;
                    boolean z6 = e76Var3.v;
                    if (z5) {
                        P0 = z6 ? e76Var3.P0(xh2Var, rb9Var2, 0, e76Var3.r(), rb9Var2.b()) : P0(xh2Var, rb9Var, r() - 1, -1, rb9Var.b());
                        e76Var3 = this;
                        xh2Var2 = xh2Var;
                        rb9Var2 = rb9Var;
                    } else if (z6) {
                        e76 e76Var4 = this;
                        xh2Var2 = xh2Var;
                        rb9Var2 = rb9Var;
                        P0 = e76Var4.P0(xh2Var2, rb9Var2, r() - 1, -1, rb9Var.b());
                        e76Var3 = e76Var4;
                    } else {
                        e76 e76Var5 = this;
                        xh2Var2 = xh2Var;
                        rb9Var2 = rb9Var;
                        P0 = e76Var5.P0(xh2Var2, rb9Var2, 0, r(), rb9Var.b());
                        e76Var3 = e76Var5;
                    }
                    if (P0 != null) {
                        int b = ((gb9) P0.getLayoutParams()).b();
                        boolean z7 = a76Var.d;
                        fs2 fs2Var6 = a76Var.a;
                        if (z7) {
                            int a2 = fs2Var6.a(P0);
                            fs2 fs2Var7 = a76Var.a;
                            a76Var.c = (Integer.MIN_VALUE == fs2Var7.a ? 0 : fs2Var7.k() - fs2Var7.a) + a2;
                        } else {
                            a76Var.c = fs2Var6.d(P0);
                        }
                        a76Var.b = b;
                        e76Var = e76Var3;
                        if (!rb9Var2.g) {
                            boolean x0 = e76Var3.x0();
                            e76Var = e76Var3;
                            if (x0) {
                                if (e76Var3.q.d(P0) < e76Var3.q.f()) {
                                    int a3 = e76Var3.q.a(P0);
                                    int j = e76Var3.q.j();
                                    e76Var = e76Var3;
                                }
                                boolean z8 = a76Var.d;
                                fs2 fs2Var8 = e76Var3.q;
                                a76Var.c = z8 ? fs2Var8.f() : fs2Var8.j();
                                e76Var = e76Var3;
                            }
                        }
                        a76Var.e = true;
                        e76Var2 = e76Var;
                    }
                    a76Var.a();
                    a76Var.b = !e76Var3.w ? rb9Var2.b() - 1 : e76Var3.Q0();
                    e76Var = e76Var3;
                    a76Var.e = true;
                    e76Var2 = e76Var;
                }
            }
            xh2Var2 = xh2Var;
            a76Var.a();
            a76Var.b = !e76Var3.w ? rb9Var2.b() - 1 : e76Var3.Q0();
            e76Var = e76Var3;
            a76Var.e = true;
            e76Var2 = e76Var;
        }
        c76 c76Var = e76Var2.p;
        c76Var.f = c76Var.j >= 0 ? 1 : -1;
        int[] iArr = e76Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        e76Var2.y0(rb9Var2, iArr);
        int j2 = e76Var2.q.j() + Math.max(0, iArr[0]);
        int g = e76Var2.q.g() + Math.max(0, iArr[1]);
        if (rb9Var2.g && (i6 = e76Var2.y) != -1 && e76Var2.A != Integer.MIN_VALUE && (m = e76Var2.m(i6)) != null) {
            boolean z9 = e76Var2.z;
            fs2 fs2Var9 = e76Var2.q;
            if (z9) {
                i7 = fs2Var9.f() - e76Var2.q.a(m);
                d2 = e76Var2.A;
            } else {
                d2 = fs2Var9.d(m) - e76Var2.q.j();
                i7 = e76Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = a76Var.d;
        boolean z11 = e76Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        e76Var2.Z0(xh2Var2, rb9Var2, a76Var, i9);
        for (int r = e76Var2.r() - 1; r >= 0; r--) {
            View q = e76Var2.q(r);
            ub9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || e76Var2.b.x.b) {
                    e76Var2.q(r);
                    e76Var2.a.z(r);
                    xh2Var2.j(q);
                    e76Var2.b.f.q(V);
                } else {
                    e76Var2.i0(r);
                    xh2Var2.i(V);
                }
            }
        }
        e76Var2.p.l = e76Var2.q.h() == 0 && e76Var2.q.e() == 0;
        e76Var2.p.getClass();
        e76Var2.p.i = 0;
        boolean z12 = a76Var.d;
        int i12 = a76Var.b;
        if (z12) {
            e76Var2.n1(i12, a76Var.c);
            c76 c76Var2 = e76Var2.p;
            c76Var2.h = j2;
            e76Var2.G0(xh2Var2, c76Var2, rb9Var2, false);
            c76 c76Var3 = e76Var2.p;
            i3 = c76Var3.b;
            int i13 = c76Var3.d;
            int i14 = c76Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            e76Var2.m1(a76Var.b, a76Var.c);
            c76 c76Var4 = e76Var2.p;
            c76Var4.h = g;
            c76Var4.d += c76Var4.e;
            e76Var2.G0(xh2Var2, c76Var4, rb9Var2, false);
            c76 c76Var5 = e76Var2.p;
            i2 = c76Var5.b;
            int i15 = c76Var5.c;
            if (i15 > 0) {
                e76Var2.n1(i13, i3);
                c76 c76Var6 = e76Var2.p;
                c76Var6.h = i15;
                e76Var2.G0(xh2Var2, c76Var6, rb9Var2, false);
                i3 = e76Var2.p.b;
            }
        } else {
            e76Var2.m1(i12, a76Var.c);
            c76 c76Var7 = e76Var2.p;
            c76Var7.h = g;
            e76Var2.G0(xh2Var2, c76Var7, rb9Var2, false);
            c76 c76Var8 = e76Var2.p;
            i2 = c76Var8.b;
            int i16 = c76Var8.d;
            int i17 = c76Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            e76Var2.n1(a76Var.b, a76Var.c);
            c76 c76Var9 = e76Var2.p;
            c76Var9.h = j2;
            c76Var9.d += c76Var9.e;
            e76Var2.G0(xh2Var2, c76Var9, rb9Var2, false);
            c76 c76Var10 = e76Var2.p;
            i3 = c76Var10.b;
            int i18 = c76Var10.c;
            if (i18 > 0) {
                e76Var2.m1(i16, i2);
                c76 c76Var11 = e76Var2.p;
                c76Var11.h = i18;
                e76Var2.G0(xh2Var2, c76Var11, rb9Var2, false);
                i2 = e76Var2.p.b;
            }
        }
        if (e76Var2.r() > 0) {
            if (e76Var2.v ^ e76Var2.w) {
                int R02 = e76Var2.R0(i2, xh2Var2, rb9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = e76Var2.S0(i4, xh2Var2, rb9Var2, false);
            } else {
                int S0 = e76Var2.S0(i3, xh2Var2, rb9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = e76Var2.R0(i5, xh2Var2, rb9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (rb9Var2.k && e76Var2.r() != 0 && !rb9Var2.g && e76Var2.x0()) {
            List list2 = (List) xh2Var2.f;
            int size = list2.size();
            int G = fb9.G(e76Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                ub9 ub9Var = (ub9) list2.get(i19);
                boolean j3 = ub9Var.j();
                View view3 = ub9Var.a;
                if (!j3) {
                    boolean z13 = ub9Var.c() < G ? true : z;
                    boolean z14 = e76Var2.v;
                    fs2 fs2Var10 = e76Var2.q;
                    if (z13 != z14) {
                        i20 += fs2Var10.b(view3);
                    } else {
                        i21 += fs2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            e76Var2.p.k = list2;
            if (i20 > 0) {
                e76Var2.n1(fb9.G(e76Var2.U0()), i3);
                c76 c76Var12 = e76Var2.p;
                c76Var12.h = i20;
                r5 = 0;
                c76Var12.c = 0;
                c76Var12.a(null);
                e76Var2.G0(xh2Var2, e76Var2.p, rb9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                e76Var2.m1(fb9.G(e76Var2.T0()), i2);
                c76 c76Var13 = e76Var2.p;
                c76Var13.h = i21;
                c76Var13.c = r5;
                list = null;
                c76Var13.a(null);
                e76Var2.G0(xh2Var2, e76Var2.p, rb9Var2, r5);
            } else {
                list = null;
            }
            e76Var2.p.k = list;
        }
        if (rb9Var2.g) {
            a76Var.c();
        } else {
            fs2 fs2Var11 = e76Var2.q;
            fs2Var11.a = fs2Var11.k();
        }
        e76Var2.s = e76Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = fb9.G(view);
        int G2 = fb9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        fs2 fs2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, fs2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, fs2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, fs2Var.d(view2));
        } else {
            g1(G2, fs2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // fb9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // fb9
    public void b0(rb9 rb9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(xh2 xh2Var, c76 c76Var) {
        ub9 U;
        ub9 U2;
        if (!c76Var.a || c76Var.l) {
            return;
        }
        int i = c76Var.g;
        int i2 = c76Var.i;
        if (c76Var.f != -1) {
            d1(xh2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(xh2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(xh2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(xh2 xh2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, xh2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, xh2Var);
                }
            }
        }
    }

    @Override // fb9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // fb9
    public final d76 d0() {
        d76 d76Var = this.B;
        if (d76Var != null) {
            d76 d76Var2 = new d76();
            d76Var2.a = d76Var.a;
            d76Var2.b = d76Var.b;
            d76Var2.c = d76Var.c;
            return d76Var2;
        }
        d76 d76Var3 = new d76();
        if (r() <= 0) {
            d76Var3.a = -1;
            return d76Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        d76Var3.c = z;
        if (z) {
            View T0 = T0();
            d76Var3.b = this.q.f() - this.q.a(T0);
            d76Var3.a = ((gb9) T0.getLayoutParams()).b();
            return d76Var3;
        }
        View U0 = U0();
        d76Var3.a = fb9.G(U0);
        d76Var3.b = this.q.d(U0) - this.q.j();
        return d76Var3;
    }

    public void d1(xh2 xh2Var, int i, int i2) {
        ub9 U;
        ub9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(xh2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(xh2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // fb9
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

    public final int f1(int i, xh2 xh2Var, rb9 rb9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, rb9Var);
        c76 c76Var = this.p;
        int G0 = G0(xh2Var, c76Var, rb9Var, false) + c76Var.g;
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

    @Override // fb9
    public int h(rb9 rb9Var) {
        return B0(rb9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        d76 d76Var = this.B;
        if (d76Var != null) {
            d76Var.a = -1;
        }
        k0();
    }

    @Override // fb9
    public int i(rb9 rb9Var) {
        return C0(rb9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        jx7 jx7Var;
        if (i != 0 && i != 1) {
            wd6.i(jl9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                jx7Var = new jx7(this, (byte) 0);
            } else {
                if (i != 1) {
                    wd6.i("invalid orientation");
                    return;
                }
                jx7Var = new jx7(this, (byte) 1);
            }
            this.q = jx7Var;
            this.C.a = jx7Var;
            this.o = i;
            k0();
        }
    }

    @Override // fb9
    public int j(rb9 rb9Var) {
        return A0(rb9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // fb9
    public int k(rb9 rb9Var) {
        return B0(rb9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // fb9
    public int l(rb9 rb9Var) {
        return C0(rb9Var);
    }

    @Override // fb9
    public int l0(int i, xh2 xh2Var, rb9 rb9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, xh2Var, rb9Var);
    }

    public final void l1(int i, int i2, boolean z, rb9 rb9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(rb9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        c76 c76Var = this.p;
        int i3 = z2 ? max2 : max;
        c76Var.h = i3;
        if (!z2) {
            max = max2;
        }
        c76Var.i = max;
        if (z2) {
            c76Var.h = this.q.g() + i3;
            View T0 = T0();
            c76 c76Var2 = this.p;
            c76Var2.e = this.v ? -1 : 1;
            int G = fb9.G(T0);
            c76 c76Var3 = this.p;
            c76Var2.d = G + c76Var3.e;
            c76Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            c76 c76Var4 = this.p;
            c76Var4.h = this.q.j() + c76Var4.h;
            c76 c76Var5 = this.p;
            c76Var5.e = this.v ? 1 : -1;
            int G2 = fb9.G(U0);
            c76 c76Var6 = this.p;
            c76Var5.d = G2 + c76Var6.e;
            c76Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        c76 c76Var7 = this.p;
        c76Var7.c = i2;
        if (z) {
            c76Var7.c = i2 - j;
        }
        c76Var7.g = j;
    }

    @Override // fb9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        d76 d76Var = this.B;
        if (d76Var != null) {
            d76Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        c76 c76Var = this.p;
        c76Var.e = this.v ? -1 : 1;
        c76Var.d = i;
        c76Var.f = 1;
        c76Var.b = i2;
        c76Var.g = TLObject.FLAG_31;
    }

    @Override // fb9
    public int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        if (this.o) {
            return f1(i, xh2Var, rb9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        c76 c76Var = this.p;
        c76Var.d = i;
        c76Var.e = this.v ? 1 : -1;
        c76Var.f = -1;
        c76Var.b = i2;
        c76Var.g = TLObject.FLAG_31;
    }

    @Override // fb9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(rb9 rb9Var, int[] iArr) {
        int i;
        int V0 = V0(rb9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(rb9 rb9Var, c76 c76Var, pn pnVar) {
        int i = c76Var.d;
        if (i < 0 || i >= rb9Var.b()) {
            return;
        }
        pnVar.b(i, Math.max(0, c76Var.g));
    }

    public e76() {
        this(1, false);
    }

    public void Z0(xh2 xh2Var, rb9 rb9Var, a76 a76Var, int i) {
    }
}
