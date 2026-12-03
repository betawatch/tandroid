// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class u86 extends zc9 {
    public int A;
    public t86 B;
    public final q86 C;
    public final r86 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public s86 p;
    public qt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public u86(int i, boolean z) {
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
        q86 q86Var = new q86();
        q86Var.c();
        this.C = q86Var;
        this.D = new r86();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(ld9 ld9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        qt2 qt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ld9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((ad9) J0.getLayoutParams()).b() - ((ad9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(qt2Var.k(), qt2Var.a(I0) - qt2Var.d(J0));
    }

    public final int B0(ld9 ld9Var) {
        if (r() != 0) {
            F0();
            qt2 qt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && ld9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (ld9Var.b() - Math.max(((ad9) J0.getLayoutParams()).b(), ((ad9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((ad9) J0.getLayoutParams()).b(), ((ad9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(qt2Var.a(I0) - qt2Var.d(J0)) / (Math.abs(((ad9) J0.getLayoutParams()).b() - ((ad9) I0.getLayoutParams()).b()) + 1))) + (qt2Var.j() - qt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(ld9 ld9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        qt2 qt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ld9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return ld9Var.b();
        }
        return (int) (((qt2Var.a(I0) - qt2Var.d(J0)) / (Math.abs(((ad9) J0.getLayoutParams()).b() - ((ad9) I0.getLayoutParams()).b()) + 1)) * ld9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < zc9.G(q(0))) != this.v ? -1 : 1;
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
            s86 s86Var = new s86();
            s86Var.a = true;
            s86Var.h = 0;
            s86Var.i = 0;
            s86Var.k = null;
            this.p = s86Var;
        }
    }

    public final int G0(dj2 dj2Var, s86 s86Var, ld9 ld9Var, boolean z) {
        int i = s86Var.c;
        int i2 = s86Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                s86Var.g = i2 + i;
            }
            b1(dj2Var, s86Var);
        }
        int i3 = s86Var.c + s86Var.h;
        while (true) {
            if ((!s86Var.l && i3 <= 0) || !s86Var.b(ld9Var)) {
                break;
            }
            r86 r86Var = this.D;
            r86Var.a = 0;
            r86Var.b = false;
            r86Var.c = false;
            r86Var.d = false;
            Y0(dj2Var, ld9Var, s86Var, r86Var);
            if (!r86Var.b) {
                int i4 = s86Var.b;
                int i5 = r86Var.a;
                s86Var.b = (s86Var.f * i5) + i4;
                if (!r86Var.c || s86Var.k != null || !ld9Var.g) {
                    s86Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = s86Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    s86Var.g = i7;
                    int i8 = s86Var.c;
                    if (i8 < 0) {
                        s86Var.g = i7 + i8;
                    }
                    b1(dj2Var, s86Var);
                }
                if (z && r86Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - s86Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ad9) O0.getLayoutParams()).b();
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
        return ((ad9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ad9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((ad9) O0.getLayoutParams()).b();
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
        int i3 = ds7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(dj2 dj2Var, ld9 ld9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = zc9.G(q);
            if (G >= 0 && G < i3) {
                if (((ad9) q.getLayoutParams()).a.j()) {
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

    @Override // zc9
    public View Q(View view, int i, dj2 dj2Var, ld9 ld9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, ld9Var);
            s86 s86Var = this.p;
            s86Var.g = TLObject.FLAG_31;
            s86Var.a = false;
            G0(dj2Var, s86Var, ld9Var, true);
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

    public final int R0(int i, dj2 dj2Var, ld9 ld9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, dj2Var, ld9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, dj2 dj2Var, ld9 ld9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, dj2Var, ld9Var);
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

    public int V0(ld9 ld9Var) {
        if (ld9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = jnc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(dj2 dj2Var, ld9 ld9Var, s86 s86Var, r86 r86Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = s86Var.c(dj2Var);
        if (c == null) {
            r86Var.b = true;
            return;
        }
        ad9 ad9Var = (ad9) c.getLayoutParams();
        List list = s86Var.k;
        boolean z = this.v;
        int i5 = s86Var.f;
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
        r86Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = s86Var.f;
            i3 = s86Var.b;
            int i7 = r86Var.a;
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
            int i9 = s86Var.f;
            int i10 = s86Var.b;
            int i11 = r86Var.a;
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
        zc9.N(c, i2, i3, i4, i);
        if (ad9Var.a.j() || ad9Var.a.m()) {
            r86Var.c = true;
        }
        r86Var.d = c.hasFocusable();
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
    @Override // zc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(dj2 dj2Var, ld9 ld9Var) {
        View view;
        dj2 dj2Var2;
        View view2;
        View P0;
        u86 u86Var;
        int i;
        int d;
        u86 u86Var2;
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
        u86 u86Var3 = this;
        ld9 ld9Var2 = ld9Var;
        int i9 = -1;
        if (!(u86Var3.B == null && u86Var3.y == -1) && ld9Var2.b() == 0) {
            f0(dj2Var);
            return;
        }
        t86 t86Var = u86Var3.B;
        if (t86Var != null && (i8 = t86Var.a) >= 0) {
            u86Var3.y = i8;
        }
        u86Var3.F0();
        boolean z = false;
        u86Var3.p.a = false;
        u86Var3.e1();
        RecyclerView recyclerView = u86Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) u86Var3.a.d).contains(view)) {
            view = null;
        }
        q86 q86Var = u86Var3.C;
        if (q86Var.e && u86Var3.y == -1 && u86Var3.B == null) {
            if (view != null && (u86Var3.q.d(view) >= u86Var3.q.f() || u86Var3.q.a(view) <= u86Var3.q.j())) {
                q86Var.b(((ad9) view.getLayoutParams()).b(), view);
            }
            dj2Var2 = dj2Var;
            u86Var2 = u86Var3;
        } else {
            q86Var.c();
            q86Var.d = u86Var3.v ^ u86Var3.w;
            if (!ld9Var2.g && (i = u86Var3.y) != -1) {
                if (i < 0 || i >= ld9Var2.b()) {
                    u86Var3.y = -1;
                    u86Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = u86Var3.y;
                    q86Var.b = i10;
                    t86 t86Var2 = u86Var3.B;
                    if (t86Var2 != null && t86Var2.a >= 0) {
                        boolean z2 = t86Var2.c;
                        q86Var.d = z2;
                        qt2 qt2Var = u86Var3.q;
                        if (z2) {
                            q86Var.c = qt2Var.f() - u86Var3.B.b;
                        } else {
                            q86Var.c = qt2Var.j() + u86Var3.B.b;
                        }
                    } else if (u86Var3.A == Integer.MIN_VALUE) {
                        View m2 = u86Var3.m(i10);
                        if (m2 == null) {
                            if (u86Var3.r() > 0) {
                                q86Var.d = (u86Var3.y < zc9.G(u86Var3.q(0))) == u86Var3.z;
                            }
                            q86Var.a();
                        } else if (u86Var3.q.b(m2) > u86Var3.q.k()) {
                            q86Var.a();
                        } else {
                            int d3 = u86Var3.q.d(m2) - u86Var3.q.j();
                            qt2 qt2Var2 = u86Var3.q;
                            if (d3 < 0) {
                                q86Var.c = qt2Var2.j();
                                q86Var.d = false;
                            } else if (qt2Var2.f() - u86Var3.q.a(m2) < 0) {
                                q86Var.c = u86Var3.q.f();
                                q86Var.d = true;
                            } else {
                                boolean z3 = q86Var.d;
                                qt2 qt2Var3 = u86Var3.q;
                                if (z3) {
                                    int a = qt2Var3.a(m2);
                                    qt2 qt2Var4 = u86Var3.q;
                                    d = (Integer.MIN_VALUE == qt2Var4.a ? 0 : qt2Var4.k() - qt2Var4.a) + a;
                                } else {
                                    d = qt2Var3.d(m2);
                                }
                                q86Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = u86Var3.z;
                        q86Var.d = z4;
                        qt2 qt2Var5 = u86Var3.q;
                        if (z4) {
                            q86Var.c = qt2Var5.f() - u86Var3.A;
                        } else {
                            q86Var.c = qt2Var5.j() + u86Var3.A;
                        }
                    }
                    dj2Var2 = dj2Var;
                    u86Var = u86Var3;
                    q86Var.e = true;
                    u86Var2 = u86Var;
                }
            }
            if (u86Var3.r() != 0) {
                RecyclerView recyclerView2 = u86Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) u86Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    ad9 ad9Var = (ad9) view2.getLayoutParams();
                    if (!ad9Var.a.j() && ad9Var.b() >= 0 && ad9Var.b() < ld9Var2.b()) {
                        q86Var.b(((ad9) view2.getLayoutParams()).b(), view2);
                        dj2Var2 = dj2Var;
                        u86Var = u86Var3;
                        q86Var.e = true;
                        u86Var2 = u86Var;
                    }
                }
                if (u86Var3.s == u86Var3.w) {
                    boolean z5 = q86Var.d;
                    boolean z6 = u86Var3.v;
                    if (z5) {
                        P0 = z6 ? u86Var3.P0(dj2Var, ld9Var2, 0, u86Var3.r(), ld9Var2.b()) : P0(dj2Var, ld9Var, r() - 1, -1, ld9Var.b());
                        u86Var3 = this;
                        dj2Var2 = dj2Var;
                        ld9Var2 = ld9Var;
                    } else if (z6) {
                        u86 u86Var4 = this;
                        dj2Var2 = dj2Var;
                        ld9Var2 = ld9Var;
                        P0 = u86Var4.P0(dj2Var2, ld9Var2, r() - 1, -1, ld9Var.b());
                        u86Var3 = u86Var4;
                    } else {
                        u86 u86Var5 = this;
                        dj2Var2 = dj2Var;
                        ld9Var2 = ld9Var;
                        P0 = u86Var5.P0(dj2Var2, ld9Var2, 0, r(), ld9Var.b());
                        u86Var3 = u86Var5;
                    }
                    if (P0 != null) {
                        int b = ((ad9) P0.getLayoutParams()).b();
                        boolean z7 = q86Var.d;
                        qt2 qt2Var6 = q86Var.a;
                        if (z7) {
                            int a2 = qt2Var6.a(P0);
                            qt2 qt2Var7 = q86Var.a;
                            q86Var.c = (Integer.MIN_VALUE == qt2Var7.a ? 0 : qt2Var7.k() - qt2Var7.a) + a2;
                        } else {
                            q86Var.c = qt2Var6.d(P0);
                        }
                        q86Var.b = b;
                        u86Var = u86Var3;
                        if (!ld9Var2.g) {
                            boolean x0 = u86Var3.x0();
                            u86Var = u86Var3;
                            if (x0) {
                                if (u86Var3.q.d(P0) < u86Var3.q.f()) {
                                    int a3 = u86Var3.q.a(P0);
                                    int j = u86Var3.q.j();
                                    u86Var = u86Var3;
                                }
                                boolean z8 = q86Var.d;
                                qt2 qt2Var8 = u86Var3.q;
                                q86Var.c = z8 ? qt2Var8.f() : qt2Var8.j();
                                u86Var = u86Var3;
                            }
                        }
                        q86Var.e = true;
                        u86Var2 = u86Var;
                    }
                    q86Var.a();
                    q86Var.b = !u86Var3.w ? ld9Var2.b() - 1 : u86Var3.Q0();
                    u86Var = u86Var3;
                    q86Var.e = true;
                    u86Var2 = u86Var;
                }
            }
            dj2Var2 = dj2Var;
            q86Var.a();
            q86Var.b = !u86Var3.w ? ld9Var2.b() - 1 : u86Var3.Q0();
            u86Var = u86Var3;
            q86Var.e = true;
            u86Var2 = u86Var;
        }
        s86 s86Var = u86Var2.p;
        s86Var.f = s86Var.j >= 0 ? 1 : -1;
        int[] iArr = u86Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        u86Var2.y0(ld9Var2, iArr);
        int j2 = u86Var2.q.j() + Math.max(0, iArr[0]);
        int g = u86Var2.q.g() + Math.max(0, iArr[1]);
        if (ld9Var2.g && (i6 = u86Var2.y) != -1 && u86Var2.A != Integer.MIN_VALUE && (m = u86Var2.m(i6)) != null) {
            boolean z9 = u86Var2.z;
            qt2 qt2Var9 = u86Var2.q;
            if (z9) {
                i7 = qt2Var9.f() - u86Var2.q.a(m);
                d2 = u86Var2.A;
            } else {
                d2 = qt2Var9.d(m) - u86Var2.q.j();
                i7 = u86Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = q86Var.d;
        boolean z11 = u86Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        u86Var2.Z0(dj2Var2, ld9Var2, q86Var, i9);
        for (int r = u86Var2.r() - 1; r >= 0; r--) {
            View q = u86Var2.q(r);
            od9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || u86Var2.b.x.b) {
                    u86Var2.q(r);
                    u86Var2.a.B(r);
                    dj2Var2.j(q);
                    u86Var2.b.f.q(V);
                } else {
                    u86Var2.i0(r);
                    dj2Var2.i(V);
                }
            }
        }
        u86Var2.p.l = u86Var2.q.h() == 0 && u86Var2.q.e() == 0;
        u86Var2.p.getClass();
        u86Var2.p.i = 0;
        boolean z12 = q86Var.d;
        int i12 = q86Var.b;
        if (z12) {
            u86Var2.n1(i12, q86Var.c);
            s86 s86Var2 = u86Var2.p;
            s86Var2.h = j2;
            u86Var2.G0(dj2Var2, s86Var2, ld9Var2, false);
            s86 s86Var3 = u86Var2.p;
            i3 = s86Var3.b;
            int i13 = s86Var3.d;
            int i14 = s86Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            u86Var2.m1(q86Var.b, q86Var.c);
            s86 s86Var4 = u86Var2.p;
            s86Var4.h = g;
            s86Var4.d += s86Var4.e;
            u86Var2.G0(dj2Var2, s86Var4, ld9Var2, false);
            s86 s86Var5 = u86Var2.p;
            i2 = s86Var5.b;
            int i15 = s86Var5.c;
            if (i15 > 0) {
                u86Var2.n1(i13, i3);
                s86 s86Var6 = u86Var2.p;
                s86Var6.h = i15;
                u86Var2.G0(dj2Var2, s86Var6, ld9Var2, false);
                i3 = u86Var2.p.b;
            }
        } else {
            u86Var2.m1(i12, q86Var.c);
            s86 s86Var7 = u86Var2.p;
            s86Var7.h = g;
            u86Var2.G0(dj2Var2, s86Var7, ld9Var2, false);
            s86 s86Var8 = u86Var2.p;
            i2 = s86Var8.b;
            int i16 = s86Var8.d;
            int i17 = s86Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            u86Var2.n1(q86Var.b, q86Var.c);
            s86 s86Var9 = u86Var2.p;
            s86Var9.h = j2;
            s86Var9.d += s86Var9.e;
            u86Var2.G0(dj2Var2, s86Var9, ld9Var2, false);
            s86 s86Var10 = u86Var2.p;
            i3 = s86Var10.b;
            int i18 = s86Var10.c;
            if (i18 > 0) {
                u86Var2.m1(i16, i2);
                s86 s86Var11 = u86Var2.p;
                s86Var11.h = i18;
                u86Var2.G0(dj2Var2, s86Var11, ld9Var2, false);
                i2 = u86Var2.p.b;
            }
        }
        if (u86Var2.r() > 0) {
            if (u86Var2.v ^ u86Var2.w) {
                int R02 = u86Var2.R0(i2, dj2Var2, ld9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = u86Var2.S0(i4, dj2Var2, ld9Var2, false);
            } else {
                int S0 = u86Var2.S0(i3, dj2Var2, ld9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = u86Var2.R0(i5, dj2Var2, ld9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (ld9Var2.k && u86Var2.r() != 0 && !ld9Var2.g && u86Var2.x0()) {
            List list2 = (List) dj2Var2.f;
            int size = list2.size();
            int G = zc9.G(u86Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                od9 od9Var = (od9) list2.get(i19);
                boolean j3 = od9Var.j();
                View view3 = od9Var.a;
                if (!j3) {
                    boolean z13 = od9Var.c() < G ? true : z;
                    boolean z14 = u86Var2.v;
                    qt2 qt2Var10 = u86Var2.q;
                    if (z13 != z14) {
                        i20 += qt2Var10.b(view3);
                    } else {
                        i21 += qt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            u86Var2.p.k = list2;
            if (i20 > 0) {
                u86Var2.n1(zc9.G(u86Var2.U0()), i3);
                s86 s86Var12 = u86Var2.p;
                s86Var12.h = i20;
                r5 = 0;
                s86Var12.c = 0;
                s86Var12.a(null);
                u86Var2.G0(dj2Var2, u86Var2.p, ld9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                u86Var2.m1(zc9.G(u86Var2.T0()), i2);
                s86 s86Var13 = u86Var2.p;
                s86Var13.h = i21;
                s86Var13.c = r5;
                list = null;
                s86Var13.a(null);
                u86Var2.G0(dj2Var2, u86Var2.p, ld9Var2, r5);
            } else {
                list = null;
            }
            u86Var2.p.k = list;
        }
        if (ld9Var2.g) {
            q86Var.c();
        } else {
            qt2 qt2Var11 = u86Var2.q;
            qt2Var11.a = qt2Var11.k();
        }
        u86Var2.s = u86Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = zc9.G(view);
        int G2 = zc9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        qt2 qt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, qt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, qt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, qt2Var.d(view2));
        } else {
            g1(G2, qt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // zc9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // zc9
    public void b0(ld9 ld9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(dj2 dj2Var, s86 s86Var) {
        od9 U;
        od9 U2;
        if (!s86Var.a || s86Var.l) {
            return;
        }
        int i = s86Var.g;
        int i2 = s86Var.i;
        if (s86Var.f != -1) {
            d1(dj2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(dj2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(dj2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(dj2 dj2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, dj2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, dj2Var);
                }
            }
        }
    }

    @Override // zc9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // zc9
    public final t86 d0() {
        t86 t86Var = this.B;
        if (t86Var != null) {
            t86 t86Var2 = new t86();
            t86Var2.a = t86Var.a;
            t86Var2.b = t86Var.b;
            t86Var2.c = t86Var.c;
            return t86Var2;
        }
        t86 t86Var3 = new t86();
        if (r() <= 0) {
            t86Var3.a = -1;
            return t86Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        t86Var3.c = z;
        if (z) {
            View T0 = T0();
            t86Var3.b = this.q.f() - this.q.a(T0);
            t86Var3.a = ((ad9) T0.getLayoutParams()).b();
            return t86Var3;
        }
        View U0 = U0();
        t86Var3.a = zc9.G(U0);
        t86Var3.b = this.q.d(U0) - this.q.j();
        return t86Var3;
    }

    public void d1(dj2 dj2Var, int i, int i2) {
        od9 U;
        od9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(dj2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(dj2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // zc9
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

    public final int f1(int i, dj2 dj2Var, ld9 ld9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, ld9Var);
        s86 s86Var = this.p;
        int G0 = G0(dj2Var, s86Var, ld9Var, false) + s86Var.g;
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

    @Override // zc9
    public int h(ld9 ld9Var) {
        return B0(ld9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        t86 t86Var = this.B;
        if (t86Var != null) {
            t86Var.a = -1;
        }
        k0();
    }

    @Override // zc9
    public int i(ld9 ld9Var) {
        return C0(ld9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        dz7 dz7Var;
        if (i != 0 && i != 1) {
            nf6.i(cn9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                dz7Var = new dz7(this, (byte) 0);
            } else {
                if (i != 1) {
                    nf6.i("invalid orientation");
                    return;
                }
                dz7Var = new dz7(this, (byte) 1);
            }
            this.q = dz7Var;
            this.C.a = dz7Var;
            this.o = i;
            k0();
        }
    }

    @Override // zc9
    public int j(ld9 ld9Var) {
        return A0(ld9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // zc9
    public int k(ld9 ld9Var) {
        return B0(ld9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // zc9
    public int l(ld9 ld9Var) {
        return C0(ld9Var);
    }

    @Override // zc9
    public int l0(int i, dj2 dj2Var, ld9 ld9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, dj2Var, ld9Var);
    }

    public final void l1(int i, int i2, boolean z, ld9 ld9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(ld9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        s86 s86Var = this.p;
        int i3 = z2 ? max2 : max;
        s86Var.h = i3;
        if (!z2) {
            max = max2;
        }
        s86Var.i = max;
        if (z2) {
            s86Var.h = this.q.g() + i3;
            View T0 = T0();
            s86 s86Var2 = this.p;
            s86Var2.e = this.v ? -1 : 1;
            int G = zc9.G(T0);
            s86 s86Var3 = this.p;
            s86Var2.d = G + s86Var3.e;
            s86Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            s86 s86Var4 = this.p;
            s86Var4.h = this.q.j() + s86Var4.h;
            s86 s86Var5 = this.p;
            s86Var5.e = this.v ? 1 : -1;
            int G2 = zc9.G(U0);
            s86 s86Var6 = this.p;
            s86Var5.d = G2 + s86Var6.e;
            s86Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        s86 s86Var7 = this.p;
        s86Var7.c = i2;
        if (z) {
            s86Var7.c = i2 - j;
        }
        s86Var7.g = j;
    }

    @Override // zc9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        t86 t86Var = this.B;
        if (t86Var != null) {
            t86Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        s86 s86Var = this.p;
        s86Var.e = this.v ? -1 : 1;
        s86Var.d = i;
        s86Var.f = 1;
        s86Var.b = i2;
        s86Var.g = TLObject.FLAG_31;
    }

    @Override // zc9
    public int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        if (this.o) {
            return f1(i, dj2Var, ld9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        s86 s86Var = this.p;
        s86Var.d = i;
        s86Var.e = this.v ? 1 : -1;
        s86Var.f = -1;
        s86Var.b = i2;
        s86Var.g = TLObject.FLAG_31;
    }

    @Override // zc9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(ld9 ld9Var, int[] iArr) {
        int i;
        int V0 = V0(ld9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(ld9 ld9Var, s86 s86Var, bo boVar) {
        int i = s86Var.d;
        if (i < 0 || i >= ld9Var.b()) {
            return;
        }
        boVar.b(i, Math.max(0, s86Var.g));
    }

    public u86() {
        this(1, false);
    }

    public void Z0(dj2 dj2Var, ld9 ld9Var, q86 q86Var, int i) {
    }
}
