// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class b86 extends jc9 {
    public int A;
    public a86 B;
    public final x76 C;
    public final y76 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public z76 p;
    public ys2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public b86(int i, boolean z) {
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
        x76 x76Var = new x76();
        x76Var.c();
        this.C = x76Var;
        this.D = new y76();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(vc9 vc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ys2 ys2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || vc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((kc9) J0.getLayoutParams()).b() - ((kc9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(ys2Var.k(), ys2Var.a(I0) - ys2Var.d(J0));
    }

    public final int B0(vc9 vc9Var) {
        if (r() != 0) {
            F0();
            ys2 ys2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && vc9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (vc9Var.b() - Math.max(((kc9) J0.getLayoutParams()).b(), ((kc9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((kc9) J0.getLayoutParams()).b(), ((kc9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(ys2Var.a(I0) - ys2Var.d(J0)) / (Math.abs(((kc9) J0.getLayoutParams()).b() - ((kc9) I0.getLayoutParams()).b()) + 1))) + (ys2Var.j() - ys2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(vc9 vc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ys2 ys2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || vc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return vc9Var.b();
        }
        return (int) (((ys2Var.a(I0) - ys2Var.d(J0)) / (Math.abs(((kc9) J0.getLayoutParams()).b() - ((kc9) I0.getLayoutParams()).b()) + 1)) * vc9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < jc9.G(q(0))) != this.v ? -1 : 1;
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
            z76 z76Var = new z76();
            z76Var.a = true;
            z76Var.h = 0;
            z76Var.i = 0;
            z76Var.k = null;
            this.p = z76Var;
        }
    }

    public final int G0(qi2 qi2Var, z76 z76Var, vc9 vc9Var, boolean z) {
        int i = z76Var.c;
        int i2 = z76Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                z76Var.g = i2 + i;
            }
            b1(qi2Var, z76Var);
        }
        int i3 = z76Var.c + z76Var.h;
        while (true) {
            if ((!z76Var.l && i3 <= 0) || !z76Var.b(vc9Var)) {
                break;
            }
            y76 y76Var = this.D;
            y76Var.a = 0;
            y76Var.b = false;
            y76Var.c = false;
            y76Var.d = false;
            Y0(qi2Var, vc9Var, z76Var, y76Var);
            if (!y76Var.b) {
                int i4 = z76Var.b;
                int i5 = y76Var.a;
                z76Var.b = (z76Var.f * i5) + i4;
                if (!y76Var.c || z76Var.k != null || !vc9Var.g) {
                    z76Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = z76Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    z76Var.g = i7;
                    int i8 = z76Var.c;
                    if (i8 < 0) {
                        z76Var.g = i7 + i8;
                    }
                    b1(qi2Var, z76Var);
                }
                if (z && y76Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - z76Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((kc9) O0.getLayoutParams()).b();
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
        return ((kc9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((kc9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((kc9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.f(i, i2, i3, i4) : this.d.f(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = nr7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.f(i, i2, i4, i3) : this.d.f(i, i2, i4, i3);
    }

    public View P0(qi2 qi2Var, vc9 vc9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = jc9.G(q);
            if (G >= 0 && G < i3) {
                if (((kc9) q.getLayoutParams()).a.j()) {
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

    @Override // jc9
    public View Q(View view, int i, qi2 qi2Var, vc9 vc9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, vc9Var);
            z76 z76Var = this.p;
            z76Var.g = TLObject.FLAG_31;
            z76Var.a = false;
            G0(qi2Var, z76Var, vc9Var, true);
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

    public final int R0(int i, qi2 qi2Var, vc9 vc9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, qi2Var, vc9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, qi2 qi2Var, vc9 vc9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, qi2Var, vc9Var);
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

    public int V0(vc9 vc9Var) {
        if (vc9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = lmc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(qi2 qi2Var, vc9 vc9Var, z76 z76Var, y76 y76Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = z76Var.c(qi2Var);
        if (c == null) {
            y76Var.b = true;
            return;
        }
        kc9 kc9Var = (kc9) c.getLayoutParams();
        List list = z76Var.k;
        boolean z = this.v;
        int i5 = z76Var.f;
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
        y76Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = z76Var.f;
            i3 = z76Var.b;
            int i7 = y76Var.a;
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
            int i9 = z76Var.f;
            int i10 = z76Var.b;
            int i11 = y76Var.a;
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
        jc9.N(c, i2, i3, i4, i);
        if (kc9Var.a.j() || kc9Var.a.m()) {
            y76Var.c = true;
        }
        y76Var.d = c.hasFocusable();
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
    @Override // jc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(qi2 qi2Var, vc9 vc9Var) {
        View view;
        qi2 qi2Var2;
        View view2;
        View P0;
        b86 b86Var;
        int i;
        int d;
        b86 b86Var2;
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
        b86 b86Var3 = this;
        vc9 vc9Var2 = vc9Var;
        int i9 = -1;
        if (!(b86Var3.B == null && b86Var3.y == -1) && vc9Var2.b() == 0) {
            f0(qi2Var);
            return;
        }
        a86 a86Var = b86Var3.B;
        if (a86Var != null && (i8 = a86Var.a) >= 0) {
            b86Var3.y = i8;
        }
        b86Var3.F0();
        boolean z = false;
        b86Var3.p.a = false;
        b86Var3.e1();
        RecyclerView recyclerView = b86Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) b86Var3.a.d).contains(view)) {
            view = null;
        }
        x76 x76Var = b86Var3.C;
        if (x76Var.e && b86Var3.y == -1 && b86Var3.B == null) {
            if (view != null && (b86Var3.q.d(view) >= b86Var3.q.f() || b86Var3.q.a(view) <= b86Var3.q.j())) {
                x76Var.b(((kc9) view.getLayoutParams()).b(), view);
            }
            qi2Var2 = qi2Var;
            b86Var2 = b86Var3;
        } else {
            x76Var.c();
            x76Var.d = b86Var3.v ^ b86Var3.w;
            if (!vc9Var2.g && (i = b86Var3.y) != -1) {
                if (i < 0 || i >= vc9Var2.b()) {
                    b86Var3.y = -1;
                    b86Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = b86Var3.y;
                    x76Var.b = i10;
                    a86 a86Var2 = b86Var3.B;
                    if (a86Var2 != null && a86Var2.a >= 0) {
                        boolean z2 = a86Var2.c;
                        x76Var.d = z2;
                        ys2 ys2Var = b86Var3.q;
                        if (z2) {
                            x76Var.c = ys2Var.f() - b86Var3.B.b;
                        } else {
                            x76Var.c = ys2Var.j() + b86Var3.B.b;
                        }
                    } else if (b86Var3.A == Integer.MIN_VALUE) {
                        View m2 = b86Var3.m(i10);
                        if (m2 == null) {
                            if (b86Var3.r() > 0) {
                                x76Var.d = (b86Var3.y < jc9.G(b86Var3.q(0))) == b86Var3.z;
                            }
                            x76Var.a();
                        } else if (b86Var3.q.b(m2) > b86Var3.q.k()) {
                            x76Var.a();
                        } else {
                            int d3 = b86Var3.q.d(m2) - b86Var3.q.j();
                            ys2 ys2Var2 = b86Var3.q;
                            if (d3 < 0) {
                                x76Var.c = ys2Var2.j();
                                x76Var.d = false;
                            } else if (ys2Var2.f() - b86Var3.q.a(m2) < 0) {
                                x76Var.c = b86Var3.q.f();
                                x76Var.d = true;
                            } else {
                                boolean z3 = x76Var.d;
                                ys2 ys2Var3 = b86Var3.q;
                                if (z3) {
                                    int a = ys2Var3.a(m2);
                                    ys2 ys2Var4 = b86Var3.q;
                                    d = (Integer.MIN_VALUE == ys2Var4.a ? 0 : ys2Var4.k() - ys2Var4.a) + a;
                                } else {
                                    d = ys2Var3.d(m2);
                                }
                                x76Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = b86Var3.z;
                        x76Var.d = z4;
                        ys2 ys2Var5 = b86Var3.q;
                        if (z4) {
                            x76Var.c = ys2Var5.f() - b86Var3.A;
                        } else {
                            x76Var.c = ys2Var5.j() + b86Var3.A;
                        }
                    }
                    qi2Var2 = qi2Var;
                    b86Var = b86Var3;
                    x76Var.e = true;
                    b86Var2 = b86Var;
                }
            }
            if (b86Var3.r() != 0) {
                RecyclerView recyclerView2 = b86Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) b86Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    kc9 kc9Var = (kc9) view2.getLayoutParams();
                    if (!kc9Var.a.j() && kc9Var.b() >= 0 && kc9Var.b() < vc9Var2.b()) {
                        x76Var.b(((kc9) view2.getLayoutParams()).b(), view2);
                        qi2Var2 = qi2Var;
                        b86Var = b86Var3;
                        x76Var.e = true;
                        b86Var2 = b86Var;
                    }
                }
                if (b86Var3.s == b86Var3.w) {
                    boolean z5 = x76Var.d;
                    boolean z6 = b86Var3.v;
                    if (z5) {
                        P0 = z6 ? b86Var3.P0(qi2Var, vc9Var2, 0, b86Var3.r(), vc9Var2.b()) : P0(qi2Var, vc9Var, r() - 1, -1, vc9Var.b());
                        b86Var3 = this;
                        qi2Var2 = qi2Var;
                        vc9Var2 = vc9Var;
                    } else if (z6) {
                        b86 b86Var4 = this;
                        qi2Var2 = qi2Var;
                        vc9Var2 = vc9Var;
                        P0 = b86Var4.P0(qi2Var2, vc9Var2, r() - 1, -1, vc9Var.b());
                        b86Var3 = b86Var4;
                    } else {
                        b86 b86Var5 = this;
                        qi2Var2 = qi2Var;
                        vc9Var2 = vc9Var;
                        P0 = b86Var5.P0(qi2Var2, vc9Var2, 0, r(), vc9Var.b());
                        b86Var3 = b86Var5;
                    }
                    if (P0 != null) {
                        int b = ((kc9) P0.getLayoutParams()).b();
                        boolean z7 = x76Var.d;
                        ys2 ys2Var6 = x76Var.a;
                        if (z7) {
                            int a2 = ys2Var6.a(P0);
                            ys2 ys2Var7 = x76Var.a;
                            x76Var.c = (Integer.MIN_VALUE == ys2Var7.a ? 0 : ys2Var7.k() - ys2Var7.a) + a2;
                        } else {
                            x76Var.c = ys2Var6.d(P0);
                        }
                        x76Var.b = b;
                        b86Var = b86Var3;
                        if (!vc9Var2.g) {
                            boolean x0 = b86Var3.x0();
                            b86Var = b86Var3;
                            if (x0) {
                                if (b86Var3.q.d(P0) < b86Var3.q.f()) {
                                    int a3 = b86Var3.q.a(P0);
                                    int j = b86Var3.q.j();
                                    b86Var = b86Var3;
                                }
                                boolean z8 = x76Var.d;
                                ys2 ys2Var8 = b86Var3.q;
                                x76Var.c = z8 ? ys2Var8.f() : ys2Var8.j();
                                b86Var = b86Var3;
                            }
                        }
                        x76Var.e = true;
                        b86Var2 = b86Var;
                    }
                    x76Var.a();
                    x76Var.b = !b86Var3.w ? vc9Var2.b() - 1 : b86Var3.Q0();
                    b86Var = b86Var3;
                    x76Var.e = true;
                    b86Var2 = b86Var;
                }
            }
            qi2Var2 = qi2Var;
            x76Var.a();
            x76Var.b = !b86Var3.w ? vc9Var2.b() - 1 : b86Var3.Q0();
            b86Var = b86Var3;
            x76Var.e = true;
            b86Var2 = b86Var;
        }
        z76 z76Var = b86Var2.p;
        z76Var.f = z76Var.j >= 0 ? 1 : -1;
        int[] iArr = b86Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        b86Var2.y0(vc9Var2, iArr);
        int j2 = b86Var2.q.j() + Math.max(0, iArr[0]);
        int g = b86Var2.q.g() + Math.max(0, iArr[1]);
        if (vc9Var2.g && (i6 = b86Var2.y) != -1 && b86Var2.A != Integer.MIN_VALUE && (m = b86Var2.m(i6)) != null) {
            boolean z9 = b86Var2.z;
            ys2 ys2Var9 = b86Var2.q;
            if (z9) {
                i7 = ys2Var9.f() - b86Var2.q.a(m);
                d2 = b86Var2.A;
            } else {
                d2 = ys2Var9.d(m) - b86Var2.q.j();
                i7 = b86Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = x76Var.d;
        boolean z11 = b86Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        b86Var2.Z0(qi2Var2, vc9Var2, x76Var, i9);
        for (int r = b86Var2.r() - 1; r >= 0; r--) {
            View q = b86Var2.q(r);
            yc9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || b86Var2.b.x.b) {
                    b86Var2.q(r);
                    b86Var2.a.B(r);
                    qi2Var2.j(q);
                    b86Var2.b.f.o(V);
                } else {
                    b86Var2.i0(r);
                    qi2Var2.i(V);
                }
            }
        }
        b86Var2.p.l = b86Var2.q.h() == 0 && b86Var2.q.e() == 0;
        b86Var2.p.getClass();
        b86Var2.p.i = 0;
        boolean z12 = x76Var.d;
        int i12 = x76Var.b;
        if (z12) {
            b86Var2.n1(i12, x76Var.c);
            z76 z76Var2 = b86Var2.p;
            z76Var2.h = j2;
            b86Var2.G0(qi2Var2, z76Var2, vc9Var2, false);
            z76 z76Var3 = b86Var2.p;
            i3 = z76Var3.b;
            int i13 = z76Var3.d;
            int i14 = z76Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            b86Var2.m1(x76Var.b, x76Var.c);
            z76 z76Var4 = b86Var2.p;
            z76Var4.h = g;
            z76Var4.d += z76Var4.e;
            b86Var2.G0(qi2Var2, z76Var4, vc9Var2, false);
            z76 z76Var5 = b86Var2.p;
            i2 = z76Var5.b;
            int i15 = z76Var5.c;
            if (i15 > 0) {
                b86Var2.n1(i13, i3);
                z76 z76Var6 = b86Var2.p;
                z76Var6.h = i15;
                b86Var2.G0(qi2Var2, z76Var6, vc9Var2, false);
                i3 = b86Var2.p.b;
            }
        } else {
            b86Var2.m1(i12, x76Var.c);
            z76 z76Var7 = b86Var2.p;
            z76Var7.h = g;
            b86Var2.G0(qi2Var2, z76Var7, vc9Var2, false);
            z76 z76Var8 = b86Var2.p;
            i2 = z76Var8.b;
            int i16 = z76Var8.d;
            int i17 = z76Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            b86Var2.n1(x76Var.b, x76Var.c);
            z76 z76Var9 = b86Var2.p;
            z76Var9.h = j2;
            z76Var9.d += z76Var9.e;
            b86Var2.G0(qi2Var2, z76Var9, vc9Var2, false);
            z76 z76Var10 = b86Var2.p;
            i3 = z76Var10.b;
            int i18 = z76Var10.c;
            if (i18 > 0) {
                b86Var2.m1(i16, i2);
                z76 z76Var11 = b86Var2.p;
                z76Var11.h = i18;
                b86Var2.G0(qi2Var2, z76Var11, vc9Var2, false);
                i2 = b86Var2.p.b;
            }
        }
        if (b86Var2.r() > 0) {
            if (b86Var2.v ^ b86Var2.w) {
                int R02 = b86Var2.R0(i2, qi2Var2, vc9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = b86Var2.S0(i4, qi2Var2, vc9Var2, false);
            } else {
                int S0 = b86Var2.S0(i3, qi2Var2, vc9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = b86Var2.R0(i5, qi2Var2, vc9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (vc9Var2.k && b86Var2.r() != 0 && !vc9Var2.g && b86Var2.x0()) {
            List list2 = (List) qi2Var2.f;
            int size = list2.size();
            int G = jc9.G(b86Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                yc9 yc9Var = (yc9) list2.get(i19);
                boolean j3 = yc9Var.j();
                View view3 = yc9Var.a;
                if (!j3) {
                    boolean z13 = yc9Var.c() < G ? true : z;
                    boolean z14 = b86Var2.v;
                    ys2 ys2Var10 = b86Var2.q;
                    if (z13 != z14) {
                        i20 += ys2Var10.b(view3);
                    } else {
                        i21 += ys2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            b86Var2.p.k = list2;
            if (i20 > 0) {
                b86Var2.n1(jc9.G(b86Var2.U0()), i3);
                z76 z76Var12 = b86Var2.p;
                z76Var12.h = i20;
                r5 = 0;
                z76Var12.c = 0;
                z76Var12.a(null);
                b86Var2.G0(qi2Var2, b86Var2.p, vc9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                b86Var2.m1(jc9.G(b86Var2.T0()), i2);
                z76 z76Var13 = b86Var2.p;
                z76Var13.h = i21;
                z76Var13.c = r5;
                list = null;
                z76Var13.a(null);
                b86Var2.G0(qi2Var2, b86Var2.p, vc9Var2, r5);
            } else {
                list = null;
            }
            b86Var2.p.k = list;
        }
        if (vc9Var2.g) {
            x76Var.c();
        } else {
            ys2 ys2Var11 = b86Var2.q;
            ys2Var11.a = ys2Var11.k();
        }
        b86Var2.s = b86Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = jc9.G(view);
        int G2 = jc9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        ys2 ys2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, ys2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, ys2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, ys2Var.d(view2));
        } else {
            g1(G2, ys2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // jc9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // jc9
    public void b0(vc9 vc9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(qi2 qi2Var, z76 z76Var) {
        yc9 U;
        yc9 U2;
        if (!z76Var.a || z76Var.l) {
            return;
        }
        int i = z76Var.g;
        int i2 = z76Var.i;
        if (z76Var.f != -1) {
            d1(qi2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(qi2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(qi2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(qi2 qi2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, qi2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, qi2Var);
                }
            }
        }
    }

    @Override // jc9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // jc9
    public final a86 d0() {
        a86 a86Var = this.B;
        if (a86Var != null) {
            a86 a86Var2 = new a86();
            a86Var2.a = a86Var.a;
            a86Var2.b = a86Var.b;
            a86Var2.c = a86Var.c;
            return a86Var2;
        }
        a86 a86Var3 = new a86();
        if (r() <= 0) {
            a86Var3.a = -1;
            return a86Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        a86Var3.c = z;
        if (z) {
            View T0 = T0();
            a86Var3.b = this.q.f() - this.q.a(T0);
            a86Var3.a = ((kc9) T0.getLayoutParams()).b();
            return a86Var3;
        }
        View U0 = U0();
        a86Var3.a = jc9.G(U0);
        a86Var3.b = this.q.d(U0) - this.q.j();
        return a86Var3;
    }

    public void d1(qi2 qi2Var, int i, int i2) {
        yc9 U;
        yc9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(qi2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(qi2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // jc9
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

    public final int f1(int i, qi2 qi2Var, vc9 vc9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, vc9Var);
        z76 z76Var = this.p;
        int G0 = G0(qi2Var, z76Var, vc9Var, false) + z76Var.g;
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

    @Override // jc9
    public int h(vc9 vc9Var) {
        return B0(vc9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        a86 a86Var = this.B;
        if (a86Var != null) {
            a86Var.a = -1;
        }
        k0();
    }

    @Override // jc9
    public int i(vc9 vc9Var) {
        return C0(vc9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        ny7 ny7Var;
        if (i != 0 && i != 1) {
            ue6.j(mm9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                ny7Var = new ny7(this, (byte) 0);
            } else {
                if (i != 1) {
                    ue6.j("invalid orientation");
                    return;
                }
                ny7Var = new ny7(this, (byte) 1);
            }
            this.q = ny7Var;
            this.C.a = ny7Var;
            this.o = i;
            k0();
        }
    }

    @Override // jc9
    public int j(vc9 vc9Var) {
        return A0(vc9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // jc9
    public int k(vc9 vc9Var) {
        return B0(vc9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // jc9
    public int l(vc9 vc9Var) {
        return C0(vc9Var);
    }

    @Override // jc9
    public int l0(int i, qi2 qi2Var, vc9 vc9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, qi2Var, vc9Var);
    }

    public final void l1(int i, int i2, boolean z, vc9 vc9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(vc9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        z76 z76Var = this.p;
        int i3 = z2 ? max2 : max;
        z76Var.h = i3;
        if (!z2) {
            max = max2;
        }
        z76Var.i = max;
        if (z2) {
            z76Var.h = this.q.g() + i3;
            View T0 = T0();
            z76 z76Var2 = this.p;
            z76Var2.e = this.v ? -1 : 1;
            int G = jc9.G(T0);
            z76 z76Var3 = this.p;
            z76Var2.d = G + z76Var3.e;
            z76Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            z76 z76Var4 = this.p;
            z76Var4.h = this.q.j() + z76Var4.h;
            z76 z76Var5 = this.p;
            z76Var5.e = this.v ? 1 : -1;
            int G2 = jc9.G(U0);
            z76 z76Var6 = this.p;
            z76Var5.d = G2 + z76Var6.e;
            z76Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        z76 z76Var7 = this.p;
        z76Var7.c = i2;
        if (z) {
            z76Var7.c = i2 - j;
        }
        z76Var7.g = j;
    }

    @Override // jc9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        a86 a86Var = this.B;
        if (a86Var != null) {
            a86Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        z76 z76Var = this.p;
        z76Var.e = this.v ? -1 : 1;
        z76Var.d = i;
        z76Var.f = 1;
        z76Var.b = i2;
        z76Var.g = TLObject.FLAG_31;
    }

    @Override // jc9
    public int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        if (this.o) {
            return f1(i, qi2Var, vc9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        z76 z76Var = this.p;
        z76Var.d = i;
        z76Var.e = this.v ? 1 : -1;
        z76Var.f = -1;
        z76Var.b = i2;
        z76Var.g = TLObject.FLAG_31;
    }

    @Override // jc9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(vc9 vc9Var, int[] iArr) {
        int i;
        int V0 = V0(vc9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(vc9 vc9Var, z76 z76Var, on onVar) {
        int i = z76Var.d;
        if (i < 0 || i >= vc9Var.b()) {
            return;
        }
        onVar.b(i, Math.max(0, z76Var.g));
    }

    public b86() {
        this(1, false);
    }

    public void Z0(qi2 qi2Var, vc9 vc9Var, x76 x76Var, int i) {
    }
}
