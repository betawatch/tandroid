// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class a66 extends y99 {
    public int A;
    public z56 B;
    public final w56 C;
    public final x56 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public y56 p;
    public es2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public a66(int i, boolean z) {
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
        w56 w56Var = new w56();
        w56Var.c();
        this.C = w56Var;
        this.D = new x56();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(ka9 ka9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        es2 es2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ka9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((z99) J0.getLayoutParams()).b() - ((z99) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(es2Var.k(), es2Var.a(I0) - es2Var.d(J0));
    }

    public final int B0(ka9 ka9Var) {
        if (r() != 0) {
            F0();
            es2 es2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && ka9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (ka9Var.b() - Math.max(((z99) J0.getLayoutParams()).b(), ((z99) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((z99) J0.getLayoutParams()).b(), ((z99) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(es2Var.a(I0) - es2Var.d(J0)) / (Math.abs(((z99) J0.getLayoutParams()).b() - ((z99) I0.getLayoutParams()).b()) + 1))) + (es2Var.j() - es2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(ka9 ka9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        es2 es2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ka9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return ka9Var.b();
        }
        return (int) (((es2Var.a(I0) - es2Var.d(J0)) / (Math.abs(((z99) J0.getLayoutParams()).b() - ((z99) I0.getLayoutParams()).b()) + 1)) * ka9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < y99.G(q(0))) != this.v ? -1 : 1;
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
            y56 y56Var = new y56();
            y56Var.a = true;
            y56Var.h = 0;
            y56Var.i = 0;
            y56Var.k = null;
            this.p = y56Var;
        }
    }

    public final int G0(wh2 wh2Var, y56 y56Var, ka9 ka9Var, boolean z) {
        int i = y56Var.c;
        int i2 = y56Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                y56Var.g = i2 + i;
            }
            b1(wh2Var, y56Var);
        }
        int i3 = y56Var.c + y56Var.h;
        while (true) {
            if ((!y56Var.l && i3 <= 0) || !y56Var.b(ka9Var)) {
                break;
            }
            x56 x56Var = this.D;
            x56Var.a = 0;
            x56Var.b = false;
            x56Var.c = false;
            x56Var.d = false;
            Y0(wh2Var, ka9Var, y56Var, x56Var);
            if (!x56Var.b) {
                int i4 = y56Var.b;
                int i5 = x56Var.a;
                y56Var.b = (y56Var.f * i5) + i4;
                if (!x56Var.c || y56Var.k != null || !ka9Var.g) {
                    y56Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = y56Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    y56Var.g = i7;
                    int i8 = y56Var.c;
                    if (i8 < 0) {
                        y56Var.g = i7 + i8;
                    }
                    b1(wh2Var, y56Var);
                }
                if (z && x56Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - y56Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((z99) O0.getLayoutParams()).b();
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
        return ((z99) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((z99) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((z99) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.x(i, i2, i3, i4) : this.d.x(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = ep7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.x(i, i2, i4, i3) : this.d.x(i, i2, i4, i3);
    }

    public View P0(wh2 wh2Var, ka9 ka9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = y99.G(q);
            if (G >= 0 && G < i3) {
                if (((z99) q.getLayoutParams()).a.j()) {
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

    @Override // y99
    public View Q(View view, int i, wh2 wh2Var, ka9 ka9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, ka9Var);
            y56 y56Var = this.p;
            y56Var.g = TLObject.FLAG_31;
            y56Var.a = false;
            G0(wh2Var, y56Var, ka9Var, true);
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

    public final int R0(int i, wh2 wh2Var, ka9 ka9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, wh2Var, ka9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, wh2 wh2Var, ka9 ka9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, wh2Var, ka9Var);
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

    public int V0(ka9 ka9Var) {
        if (ka9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zjc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(wh2 wh2Var, ka9 ka9Var, y56 y56Var, x56 x56Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = y56Var.c(wh2Var);
        if (c == null) {
            x56Var.b = true;
            return;
        }
        z99 z99Var = (z99) c.getLayoutParams();
        List list = y56Var.k;
        boolean z = this.v;
        int i5 = y56Var.f;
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
        x56Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = y56Var.f;
            i3 = y56Var.b;
            int i7 = x56Var.a;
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
            int i9 = y56Var.f;
            int i10 = y56Var.b;
            int i11 = x56Var.a;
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
        y99.N(c, i2, i3, i4, i);
        if (z99Var.a.j() || z99Var.a.m()) {
            x56Var.c = true;
        }
        x56Var.d = c.hasFocusable();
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
    @Override // y99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(wh2 wh2Var, ka9 ka9Var) {
        View view;
        wh2 wh2Var2;
        View view2;
        View P0;
        a66 a66Var;
        int i;
        int d;
        a66 a66Var2;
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
        a66 a66Var3 = this;
        ka9 ka9Var2 = ka9Var;
        int i9 = -1;
        if (!(a66Var3.B == null && a66Var3.y == -1) && ka9Var2.b() == 0) {
            f0(wh2Var);
            return;
        }
        z56 z56Var = a66Var3.B;
        if (z56Var != null && (i8 = z56Var.a) >= 0) {
            a66Var3.y = i8;
        }
        a66Var3.F0();
        boolean z = false;
        a66Var3.p.a = false;
        a66Var3.e1();
        RecyclerView recyclerView = a66Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) a66Var3.a.d).contains(view)) {
            view = null;
        }
        w56 w56Var = a66Var3.C;
        if (w56Var.e && a66Var3.y == -1 && a66Var3.B == null) {
            if (view != null && (a66Var3.q.d(view) >= a66Var3.q.f() || a66Var3.q.a(view) <= a66Var3.q.j())) {
                w56Var.b(((z99) view.getLayoutParams()).b(), view);
            }
            wh2Var2 = wh2Var;
            a66Var2 = a66Var3;
        } else {
            w56Var.c();
            w56Var.d = a66Var3.v ^ a66Var3.w;
            if (!ka9Var2.g && (i = a66Var3.y) != -1) {
                if (i < 0 || i >= ka9Var2.b()) {
                    a66Var3.y = -1;
                    a66Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = a66Var3.y;
                    w56Var.b = i10;
                    z56 z56Var2 = a66Var3.B;
                    if (z56Var2 != null && z56Var2.a >= 0) {
                        boolean z2 = z56Var2.c;
                        w56Var.d = z2;
                        es2 es2Var = a66Var3.q;
                        if (z2) {
                            w56Var.c = es2Var.f() - a66Var3.B.b;
                        } else {
                            w56Var.c = es2Var.j() + a66Var3.B.b;
                        }
                    } else if (a66Var3.A == Integer.MIN_VALUE) {
                        View m2 = a66Var3.m(i10);
                        if (m2 == null) {
                            if (a66Var3.r() > 0) {
                                w56Var.d = (a66Var3.y < y99.G(a66Var3.q(0))) == a66Var3.z;
                            }
                            w56Var.a();
                        } else if (a66Var3.q.b(m2) > a66Var3.q.k()) {
                            w56Var.a();
                        } else {
                            int d3 = a66Var3.q.d(m2) - a66Var3.q.j();
                            es2 es2Var2 = a66Var3.q;
                            if (d3 < 0) {
                                w56Var.c = es2Var2.j();
                                w56Var.d = false;
                            } else if (es2Var2.f() - a66Var3.q.a(m2) < 0) {
                                w56Var.c = a66Var3.q.f();
                                w56Var.d = true;
                            } else {
                                boolean z3 = w56Var.d;
                                es2 es2Var3 = a66Var3.q;
                                if (z3) {
                                    int a = es2Var3.a(m2);
                                    es2 es2Var4 = a66Var3.q;
                                    d = (Integer.MIN_VALUE == es2Var4.a ? 0 : es2Var4.k() - es2Var4.a) + a;
                                } else {
                                    d = es2Var3.d(m2);
                                }
                                w56Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = a66Var3.z;
                        w56Var.d = z4;
                        es2 es2Var5 = a66Var3.q;
                        if (z4) {
                            w56Var.c = es2Var5.f() - a66Var3.A;
                        } else {
                            w56Var.c = es2Var5.j() + a66Var3.A;
                        }
                    }
                    wh2Var2 = wh2Var;
                    a66Var = a66Var3;
                    w56Var.e = true;
                    a66Var2 = a66Var;
                }
            }
            if (a66Var3.r() != 0) {
                RecyclerView recyclerView2 = a66Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) a66Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    z99 z99Var = (z99) view2.getLayoutParams();
                    if (!z99Var.a.j() && z99Var.b() >= 0 && z99Var.b() < ka9Var2.b()) {
                        w56Var.b(((z99) view2.getLayoutParams()).b(), view2);
                        wh2Var2 = wh2Var;
                        a66Var = a66Var3;
                        w56Var.e = true;
                        a66Var2 = a66Var;
                    }
                }
                if (a66Var3.s == a66Var3.w) {
                    boolean z5 = w56Var.d;
                    boolean z6 = a66Var3.v;
                    if (z5) {
                        P0 = z6 ? a66Var3.P0(wh2Var, ka9Var2, 0, a66Var3.r(), ka9Var2.b()) : P0(wh2Var, ka9Var, r() - 1, -1, ka9Var.b());
                        a66Var3 = this;
                        wh2Var2 = wh2Var;
                        ka9Var2 = ka9Var;
                    } else if (z6) {
                        a66 a66Var4 = this;
                        wh2Var2 = wh2Var;
                        ka9Var2 = ka9Var;
                        P0 = a66Var4.P0(wh2Var2, ka9Var2, r() - 1, -1, ka9Var.b());
                        a66Var3 = a66Var4;
                    } else {
                        a66 a66Var5 = this;
                        wh2Var2 = wh2Var;
                        ka9Var2 = ka9Var;
                        P0 = a66Var5.P0(wh2Var2, ka9Var2, 0, r(), ka9Var.b());
                        a66Var3 = a66Var5;
                    }
                    if (P0 != null) {
                        int b = ((z99) P0.getLayoutParams()).b();
                        boolean z7 = w56Var.d;
                        es2 es2Var6 = w56Var.a;
                        if (z7) {
                            int a2 = es2Var6.a(P0);
                            es2 es2Var7 = w56Var.a;
                            w56Var.c = (Integer.MIN_VALUE == es2Var7.a ? 0 : es2Var7.k() - es2Var7.a) + a2;
                        } else {
                            w56Var.c = es2Var6.d(P0);
                        }
                        w56Var.b = b;
                        a66Var = a66Var3;
                        if (!ka9Var2.g) {
                            boolean x0 = a66Var3.x0();
                            a66Var = a66Var3;
                            if (x0) {
                                if (a66Var3.q.d(P0) < a66Var3.q.f()) {
                                    int a3 = a66Var3.q.a(P0);
                                    int j = a66Var3.q.j();
                                    a66Var = a66Var3;
                                }
                                boolean z8 = w56Var.d;
                                es2 es2Var8 = a66Var3.q;
                                w56Var.c = z8 ? es2Var8.f() : es2Var8.j();
                                a66Var = a66Var3;
                            }
                        }
                        w56Var.e = true;
                        a66Var2 = a66Var;
                    }
                    w56Var.a();
                    w56Var.b = !a66Var3.w ? ka9Var2.b() - 1 : a66Var3.Q0();
                    a66Var = a66Var3;
                    w56Var.e = true;
                    a66Var2 = a66Var;
                }
            }
            wh2Var2 = wh2Var;
            w56Var.a();
            w56Var.b = !a66Var3.w ? ka9Var2.b() - 1 : a66Var3.Q0();
            a66Var = a66Var3;
            w56Var.e = true;
            a66Var2 = a66Var;
        }
        y56 y56Var = a66Var2.p;
        y56Var.f = y56Var.j >= 0 ? 1 : -1;
        int[] iArr = a66Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        a66Var2.y0(ka9Var2, iArr);
        int j2 = a66Var2.q.j() + Math.max(0, iArr[0]);
        int g = a66Var2.q.g() + Math.max(0, iArr[1]);
        if (ka9Var2.g && (i6 = a66Var2.y) != -1 && a66Var2.A != Integer.MIN_VALUE && (m = a66Var2.m(i6)) != null) {
            boolean z9 = a66Var2.z;
            es2 es2Var9 = a66Var2.q;
            if (z9) {
                i7 = es2Var9.f() - a66Var2.q.a(m);
                d2 = a66Var2.A;
            } else {
                d2 = es2Var9.d(m) - a66Var2.q.j();
                i7 = a66Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = w56Var.d;
        boolean z11 = a66Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        a66Var2.Z0(wh2Var2, ka9Var2, w56Var, i9);
        for (int r = a66Var2.r() - 1; r >= 0; r--) {
            View q = a66Var2.q(r);
            na9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || a66Var2.b.x.b) {
                    a66Var2.q(r);
                    a66Var2.a.z(r);
                    wh2Var2.j(q);
                    a66Var2.b.f.q(V);
                } else {
                    a66Var2.i0(r);
                    wh2Var2.i(V);
                }
            }
        }
        a66Var2.p.l = a66Var2.q.h() == 0 && a66Var2.q.e() == 0;
        a66Var2.p.getClass();
        a66Var2.p.i = 0;
        boolean z12 = w56Var.d;
        int i12 = w56Var.b;
        if (z12) {
            a66Var2.n1(i12, w56Var.c);
            y56 y56Var2 = a66Var2.p;
            y56Var2.h = j2;
            a66Var2.G0(wh2Var2, y56Var2, ka9Var2, false);
            y56 y56Var3 = a66Var2.p;
            i3 = y56Var3.b;
            int i13 = y56Var3.d;
            int i14 = y56Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            a66Var2.m1(w56Var.b, w56Var.c);
            y56 y56Var4 = a66Var2.p;
            y56Var4.h = g;
            y56Var4.d += y56Var4.e;
            a66Var2.G0(wh2Var2, y56Var4, ka9Var2, false);
            y56 y56Var5 = a66Var2.p;
            i2 = y56Var5.b;
            int i15 = y56Var5.c;
            if (i15 > 0) {
                a66Var2.n1(i13, i3);
                y56 y56Var6 = a66Var2.p;
                y56Var6.h = i15;
                a66Var2.G0(wh2Var2, y56Var6, ka9Var2, false);
                i3 = a66Var2.p.b;
            }
        } else {
            a66Var2.m1(i12, w56Var.c);
            y56 y56Var7 = a66Var2.p;
            y56Var7.h = g;
            a66Var2.G0(wh2Var2, y56Var7, ka9Var2, false);
            y56 y56Var8 = a66Var2.p;
            i2 = y56Var8.b;
            int i16 = y56Var8.d;
            int i17 = y56Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            a66Var2.n1(w56Var.b, w56Var.c);
            y56 y56Var9 = a66Var2.p;
            y56Var9.h = j2;
            y56Var9.d += y56Var9.e;
            a66Var2.G0(wh2Var2, y56Var9, ka9Var2, false);
            y56 y56Var10 = a66Var2.p;
            i3 = y56Var10.b;
            int i18 = y56Var10.c;
            if (i18 > 0) {
                a66Var2.m1(i16, i2);
                y56 y56Var11 = a66Var2.p;
                y56Var11.h = i18;
                a66Var2.G0(wh2Var2, y56Var11, ka9Var2, false);
                i2 = a66Var2.p.b;
            }
        }
        if (a66Var2.r() > 0) {
            if (a66Var2.v ^ a66Var2.w) {
                int R02 = a66Var2.R0(i2, wh2Var2, ka9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = a66Var2.S0(i4, wh2Var2, ka9Var2, false);
            } else {
                int S0 = a66Var2.S0(i3, wh2Var2, ka9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = a66Var2.R0(i5, wh2Var2, ka9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (ka9Var2.k && a66Var2.r() != 0 && !ka9Var2.g && a66Var2.x0()) {
            List list2 = (List) wh2Var2.f;
            int size = list2.size();
            int G = y99.G(a66Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                na9 na9Var = (na9) list2.get(i19);
                boolean j3 = na9Var.j();
                View view3 = na9Var.a;
                if (!j3) {
                    boolean z13 = na9Var.c() < G ? true : z;
                    boolean z14 = a66Var2.v;
                    es2 es2Var10 = a66Var2.q;
                    if (z13 != z14) {
                        i20 += es2Var10.b(view3);
                    } else {
                        i21 += es2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            a66Var2.p.k = list2;
            if (i20 > 0) {
                a66Var2.n1(y99.G(a66Var2.U0()), i3);
                y56 y56Var12 = a66Var2.p;
                y56Var12.h = i20;
                r5 = 0;
                y56Var12.c = 0;
                y56Var12.a(null);
                a66Var2.G0(wh2Var2, a66Var2.p, ka9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                a66Var2.m1(y99.G(a66Var2.T0()), i2);
                y56 y56Var13 = a66Var2.p;
                y56Var13.h = i21;
                y56Var13.c = r5;
                list = null;
                y56Var13.a(null);
                a66Var2.G0(wh2Var2, a66Var2.p, ka9Var2, r5);
            } else {
                list = null;
            }
            a66Var2.p.k = list;
        }
        if (ka9Var2.g) {
            w56Var.c();
        } else {
            es2 es2Var11 = a66Var2.q;
            es2Var11.a = es2Var11.k();
        }
        a66Var2.s = a66Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = y99.G(view);
        int G2 = y99.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        es2 es2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, es2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, es2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, es2Var.d(view2));
        } else {
            g1(G2, es2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // y99
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // y99
    public void b0(ka9 ka9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(wh2 wh2Var, y56 y56Var) {
        na9 U;
        na9 U2;
        if (!y56Var.a || y56Var.l) {
            return;
        }
        int i = y56Var.g;
        int i2 = y56Var.i;
        if (y56Var.f != -1) {
            d1(wh2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(wh2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(wh2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(wh2 wh2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, wh2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, wh2Var);
                }
            }
        }
    }

    @Override // y99
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // y99
    public final z56 d0() {
        z56 z56Var = this.B;
        if (z56Var != null) {
            z56 z56Var2 = new z56();
            z56Var2.a = z56Var.a;
            z56Var2.b = z56Var.b;
            z56Var2.c = z56Var.c;
            return z56Var2;
        }
        z56 z56Var3 = new z56();
        if (r() <= 0) {
            z56Var3.a = -1;
            return z56Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        z56Var3.c = z;
        if (z) {
            View T0 = T0();
            z56Var3.b = this.q.f() - this.q.a(T0);
            z56Var3.a = ((z99) T0.getLayoutParams()).b();
            return z56Var3;
        }
        View U0 = U0();
        z56Var3.a = y99.G(U0);
        z56Var3.b = this.q.d(U0) - this.q.j();
        return z56Var3;
    }

    public void d1(wh2 wh2Var, int i, int i2) {
        na9 U;
        na9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(wh2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(wh2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // y99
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

    public final int f1(int i, wh2 wh2Var, ka9 ka9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, ka9Var);
        y56 y56Var = this.p;
        int G0 = G0(wh2Var, y56Var, ka9Var, false) + y56Var.g;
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

    @Override // y99
    public int h(ka9 ka9Var) {
        return B0(ka9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        z56 z56Var = this.B;
        if (z56Var != null) {
            z56Var.a = -1;
        }
        k0();
    }

    @Override // y99
    public int i(ka9 ka9Var) {
        return C0(ka9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        cw7 cw7Var;
        if (i != 0 && i != 1) {
            kr5.i(ck9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                cw7Var = new cw7(this, (byte) 0);
            } else {
                if (i != 1) {
                    kr5.i("invalid orientation");
                    return;
                }
                cw7Var = new cw7(this, (byte) 1);
            }
            this.q = cw7Var;
            this.C.a = cw7Var;
            this.o = i;
            k0();
        }
    }

    @Override // y99
    public int j(ka9 ka9Var) {
        return A0(ka9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // y99
    public int k(ka9 ka9Var) {
        return B0(ka9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // y99
    public int l(ka9 ka9Var) {
        return C0(ka9Var);
    }

    @Override // y99
    public int l0(int i, wh2 wh2Var, ka9 ka9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, wh2Var, ka9Var);
    }

    public final void l1(int i, int i2, boolean z, ka9 ka9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(ka9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        y56 y56Var = this.p;
        int i3 = z2 ? max2 : max;
        y56Var.h = i3;
        if (!z2) {
            max = max2;
        }
        y56Var.i = max;
        if (z2) {
            y56Var.h = this.q.g() + i3;
            View T0 = T0();
            y56 y56Var2 = this.p;
            y56Var2.e = this.v ? -1 : 1;
            int G = y99.G(T0);
            y56 y56Var3 = this.p;
            y56Var2.d = G + y56Var3.e;
            y56Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            y56 y56Var4 = this.p;
            y56Var4.h = this.q.j() + y56Var4.h;
            y56 y56Var5 = this.p;
            y56Var5.e = this.v ? 1 : -1;
            int G2 = y99.G(U0);
            y56 y56Var6 = this.p;
            y56Var5.d = G2 + y56Var6.e;
            y56Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        y56 y56Var7 = this.p;
        y56Var7.c = i2;
        if (z) {
            y56Var7.c = i2 - j;
        }
        y56Var7.g = j;
    }

    @Override // y99
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        z56 z56Var = this.B;
        if (z56Var != null) {
            z56Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        y56 y56Var = this.p;
        y56Var.e = this.v ? -1 : 1;
        y56Var.d = i;
        y56Var.f = 1;
        y56Var.b = i2;
        y56Var.g = TLObject.FLAG_31;
    }

    @Override // y99
    public int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        if (this.o) {
            return f1(i, wh2Var, ka9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        y56 y56Var = this.p;
        y56Var.d = i;
        y56Var.e = this.v ? 1 : -1;
        y56Var.f = -1;
        y56Var.b = i2;
        y56Var.g = TLObject.FLAG_31;
    }

    @Override // y99
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(ka9 ka9Var, int[] iArr) {
        int i;
        int V0 = V0(ka9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(ka9 ka9Var, y56 y56Var, on onVar) {
        int i = y56Var.d;
        if (i < 0 || i >= ka9Var.b()) {
            return;
        }
        onVar.b(i, Math.max(0, y56Var.g));
    }

    public a66() {
        this(1, false);
    }

    public void Z0(wh2 wh2Var, ka9 ka9Var, w56 w56Var, int i) {
    }
}
