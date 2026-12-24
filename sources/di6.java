// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class di6 extends gp9 {
    public int A;
    public ci6 B;
    public final zh6 C;
    public final ai6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public bi6 p;
    public uw2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public di6(int i, boolean z) {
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
        zh6 zh6Var = new zh6();
        zh6Var.c();
        this.C = zh6Var;
        this.D = new ai6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(sp9 sp9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        uw2 uw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || sp9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((hp9) J0.getLayoutParams()).a() - ((hp9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(uw2Var.k(), uw2Var.a(I0) - uw2Var.d(J0));
    }

    public final int B0(sp9 sp9Var) {
        if (r() != 0) {
            F0();
            uw2 uw2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && sp9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (sp9Var.b() - Math.max(((hp9) J0.getLayoutParams()).a(), ((hp9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((hp9) J0.getLayoutParams()).a(), ((hp9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(uw2Var.a(I0) - uw2Var.d(J0)) / (Math.abs(((hp9) J0.getLayoutParams()).a() - ((hp9) I0.getLayoutParams()).a()) + 1))) + (uw2Var.j() - uw2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(sp9 sp9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        uw2 uw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || sp9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return sp9Var.b();
        }
        return (int) (((uw2Var.a(I0) - uw2Var.d(J0)) / (Math.abs(((hp9) J0.getLayoutParams()).a() - ((hp9) I0.getLayoutParams()).a()) + 1)) * sp9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < gp9.G(q(0))) != this.v ? -1 : 1;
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
            bi6 bi6Var = new bi6();
            bi6Var.a = true;
            bi6Var.h = 0;
            bi6Var.i = 0;
            bi6Var.k = null;
            this.p = bi6Var;
        }
    }

    public final int G0(em2 em2Var, bi6 bi6Var, sp9 sp9Var, boolean z) {
        int i = bi6Var.c;
        int i2 = bi6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                bi6Var.g = i2 + i;
            }
            b1(em2Var, bi6Var);
        }
        int i3 = bi6Var.c + bi6Var.h;
        while (true) {
            if ((!bi6Var.l && i3 <= 0) || !bi6Var.b(sp9Var)) {
                break;
            }
            ai6 ai6Var = this.D;
            ai6Var.a = 0;
            ai6Var.b = false;
            ai6Var.c = false;
            ai6Var.d = false;
            Y0(em2Var, sp9Var, bi6Var, ai6Var);
            if (!ai6Var.b) {
                int i4 = bi6Var.b;
                int i5 = ai6Var.a;
                bi6Var.b = (bi6Var.f * i5) + i4;
                if (!ai6Var.c || bi6Var.k != null || !sp9Var.g) {
                    bi6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = bi6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    bi6Var.g = i7;
                    int i8 = bi6Var.c;
                    if (i8 < 0) {
                        bi6Var.g = i7 + i8;
                    }
                    b1(em2Var, bi6Var);
                }
                if (z && ai6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - bi6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((hp9) O0.getLayoutParams()).a();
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
        return ((hp9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((hp9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((hp9) O0.getLayoutParams()).a();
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
        int i3 = j38.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(em2 em2Var, sp9 sp9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = gp9.G(q);
            if (G >= 0 && G < i3) {
                if (((hp9) q.getLayoutParams()).a.j()) {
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

    @Override // gp9
    public View Q(View view, int i, em2 em2Var, sp9 sp9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, sp9Var);
            bi6 bi6Var = this.p;
            bi6Var.g = TLObject.FLAG_31;
            bi6Var.a = false;
            G0(em2Var, bi6Var, sp9Var, true);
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

    public final int R0(int i, em2 em2Var, sp9 sp9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, em2Var, sp9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, em2 em2Var, sp9 sp9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, em2Var, sp9Var);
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

    public int V0(sp9 sp9Var) {
        if (sp9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = m4d.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(em2 em2Var, sp9 sp9Var, bi6 bi6Var, ai6 ai6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = bi6Var.c(em2Var);
        if (c == null) {
            ai6Var.b = true;
            return;
        }
        hp9 hp9Var = (hp9) c.getLayoutParams();
        List list = bi6Var.k;
        boolean z = this.v;
        int i5 = bi6Var.f;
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
        ai6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = bi6Var.f;
            i3 = bi6Var.b;
            int i7 = ai6Var.a;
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
            int i9 = bi6Var.f;
            int i10 = bi6Var.b;
            int i11 = ai6Var.a;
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
        gp9.N(c, i2, i3, i4, i);
        if (hp9Var.a.j() || hp9Var.a.m()) {
            ai6Var.c = true;
        }
        ai6Var.d = c.hasFocusable();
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
    @Override // gp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(em2 em2Var, sp9 sp9Var) {
        View view;
        em2 em2Var2;
        View view2;
        View P0;
        di6 di6Var;
        int i;
        int d;
        di6 di6Var2;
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
        di6 di6Var3 = this;
        sp9 sp9Var2 = sp9Var;
        int i9 = -1;
        if (!(di6Var3.B == null && di6Var3.y == -1) && sp9Var2.b() == 0) {
            f0(em2Var);
            return;
        }
        ci6 ci6Var = di6Var3.B;
        if (ci6Var != null && (i8 = ci6Var.a) >= 0) {
            di6Var3.y = i8;
        }
        di6Var3.F0();
        boolean z = false;
        di6Var3.p.a = false;
        di6Var3.e1();
        RecyclerView recyclerView = di6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) di6Var3.a.d).contains(view)) {
            view = null;
        }
        zh6 zh6Var = di6Var3.C;
        if (zh6Var.e && di6Var3.y == -1 && di6Var3.B == null) {
            if (view != null && (di6Var3.q.d(view) >= di6Var3.q.f() || di6Var3.q.a(view) <= di6Var3.q.j())) {
                zh6Var.b(((hp9) view.getLayoutParams()).a(), view);
            }
            em2Var2 = em2Var;
            di6Var2 = di6Var3;
        } else {
            zh6Var.c();
            zh6Var.d = di6Var3.v ^ di6Var3.w;
            if (!sp9Var2.g && (i = di6Var3.y) != -1) {
                if (i < 0 || i >= sp9Var2.b()) {
                    di6Var3.y = -1;
                    di6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = di6Var3.y;
                    zh6Var.b = i10;
                    ci6 ci6Var2 = di6Var3.B;
                    if (ci6Var2 != null && ci6Var2.a >= 0) {
                        boolean z2 = ci6Var2.c;
                        zh6Var.d = z2;
                        uw2 uw2Var = di6Var3.q;
                        if (z2) {
                            zh6Var.c = uw2Var.f() - di6Var3.B.b;
                        } else {
                            zh6Var.c = uw2Var.j() + di6Var3.B.b;
                        }
                    } else if (di6Var3.A == Integer.MIN_VALUE) {
                        View m2 = di6Var3.m(i10);
                        if (m2 == null) {
                            if (di6Var3.r() > 0) {
                                zh6Var.d = (di6Var3.y < gp9.G(di6Var3.q(0))) == di6Var3.z;
                            }
                            zh6Var.a();
                        } else if (di6Var3.q.b(m2) > di6Var3.q.k()) {
                            zh6Var.a();
                        } else {
                            int d3 = di6Var3.q.d(m2) - di6Var3.q.j();
                            uw2 uw2Var2 = di6Var3.q;
                            if (d3 < 0) {
                                zh6Var.c = uw2Var2.j();
                                zh6Var.d = false;
                            } else if (uw2Var2.f() - di6Var3.q.a(m2) < 0) {
                                zh6Var.c = di6Var3.q.f();
                                zh6Var.d = true;
                            } else {
                                boolean z3 = zh6Var.d;
                                uw2 uw2Var3 = di6Var3.q;
                                if (z3) {
                                    int a = uw2Var3.a(m2);
                                    uw2 uw2Var4 = di6Var3.q;
                                    d = (Integer.MIN_VALUE == uw2Var4.a ? 0 : uw2Var4.k() - uw2Var4.a) + a;
                                } else {
                                    d = uw2Var3.d(m2);
                                }
                                zh6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = di6Var3.z;
                        zh6Var.d = z4;
                        uw2 uw2Var5 = di6Var3.q;
                        if (z4) {
                            zh6Var.c = uw2Var5.f() - di6Var3.A;
                        } else {
                            zh6Var.c = uw2Var5.j() + di6Var3.A;
                        }
                    }
                    em2Var2 = em2Var;
                    di6Var = di6Var3;
                    zh6Var.e = true;
                    di6Var2 = di6Var;
                }
            }
            if (di6Var3.r() != 0) {
                RecyclerView recyclerView2 = di6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) di6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    hp9 hp9Var = (hp9) view2.getLayoutParams();
                    if (!hp9Var.a.j() && hp9Var.a() >= 0 && hp9Var.a() < sp9Var2.b()) {
                        zh6Var.b(((hp9) view2.getLayoutParams()).a(), view2);
                        em2Var2 = em2Var;
                        di6Var = di6Var3;
                        zh6Var.e = true;
                        di6Var2 = di6Var;
                    }
                }
                if (di6Var3.s == di6Var3.w) {
                    boolean z5 = zh6Var.d;
                    boolean z6 = di6Var3.v;
                    if (z5) {
                        P0 = z6 ? di6Var3.P0(em2Var, sp9Var2, 0, di6Var3.r(), sp9Var2.b()) : P0(em2Var, sp9Var, r() - 1, -1, sp9Var.b());
                        di6Var3 = this;
                        em2Var2 = em2Var;
                        sp9Var2 = sp9Var;
                    } else if (z6) {
                        di6 di6Var4 = this;
                        em2Var2 = em2Var;
                        sp9Var2 = sp9Var;
                        P0 = di6Var4.P0(em2Var2, sp9Var2, r() - 1, -1, sp9Var.b());
                        di6Var3 = di6Var4;
                    } else {
                        di6 di6Var5 = this;
                        em2Var2 = em2Var;
                        sp9Var2 = sp9Var;
                        P0 = di6Var5.P0(em2Var2, sp9Var2, 0, r(), sp9Var.b());
                        di6Var3 = di6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((hp9) P0.getLayoutParams()).a();
                        boolean z7 = zh6Var.d;
                        uw2 uw2Var6 = zh6Var.a;
                        if (z7) {
                            int a3 = uw2Var6.a(P0);
                            uw2 uw2Var7 = zh6Var.a;
                            zh6Var.c = (Integer.MIN_VALUE == uw2Var7.a ? 0 : uw2Var7.k() - uw2Var7.a) + a3;
                        } else {
                            zh6Var.c = uw2Var6.d(P0);
                        }
                        zh6Var.b = a2;
                        di6Var = di6Var3;
                        if (!sp9Var2.g) {
                            boolean x0 = di6Var3.x0();
                            di6Var = di6Var3;
                            if (x0) {
                                if (di6Var3.q.d(P0) < di6Var3.q.f()) {
                                    int a4 = di6Var3.q.a(P0);
                                    int j = di6Var3.q.j();
                                    di6Var = di6Var3;
                                }
                                boolean z8 = zh6Var.d;
                                uw2 uw2Var8 = di6Var3.q;
                                zh6Var.c = z8 ? uw2Var8.f() : uw2Var8.j();
                                di6Var = di6Var3;
                            }
                        }
                        zh6Var.e = true;
                        di6Var2 = di6Var;
                    }
                    zh6Var.a();
                    zh6Var.b = !di6Var3.w ? sp9Var2.b() - 1 : di6Var3.Q0();
                    di6Var = di6Var3;
                    zh6Var.e = true;
                    di6Var2 = di6Var;
                }
            }
            em2Var2 = em2Var;
            zh6Var.a();
            zh6Var.b = !di6Var3.w ? sp9Var2.b() - 1 : di6Var3.Q0();
            di6Var = di6Var3;
            zh6Var.e = true;
            di6Var2 = di6Var;
        }
        bi6 bi6Var = di6Var2.p;
        bi6Var.f = bi6Var.j >= 0 ? 1 : -1;
        int[] iArr = di6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        di6Var2.y0(sp9Var2, iArr);
        int j2 = di6Var2.q.j() + Math.max(0, iArr[0]);
        int g = di6Var2.q.g() + Math.max(0, iArr[1]);
        if (sp9Var2.g && (i6 = di6Var2.y) != -1 && di6Var2.A != Integer.MIN_VALUE && (m = di6Var2.m(i6)) != null) {
            boolean z9 = di6Var2.z;
            uw2 uw2Var9 = di6Var2.q;
            if (z9) {
                i7 = uw2Var9.f() - di6Var2.q.a(m);
                d2 = di6Var2.A;
            } else {
                d2 = uw2Var9.d(m) - di6Var2.q.j();
                i7 = di6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = zh6Var.d;
        boolean z11 = di6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        di6Var2.Z0(em2Var2, sp9Var2, zh6Var, i9);
        for (int r = di6Var2.r() - 1; r >= 0; r--) {
            View q = di6Var2.q(r);
            vp9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || di6Var2.b.x.b) {
                    di6Var2.q(r);
                    di6Var2.a.t(r);
                    em2Var2.j(q);
                    di6Var2.b.f.B(X);
                } else {
                    di6Var2.i0(r);
                    em2Var2.i(X);
                }
            }
        }
        di6Var2.p.l = di6Var2.q.h() == 0 && di6Var2.q.e() == 0;
        di6Var2.p.getClass();
        di6Var2.p.i = 0;
        boolean z12 = zh6Var.d;
        int i12 = zh6Var.b;
        if (z12) {
            di6Var2.n1(i12, zh6Var.c);
            bi6 bi6Var2 = di6Var2.p;
            bi6Var2.h = j2;
            di6Var2.G0(em2Var2, bi6Var2, sp9Var2, false);
            bi6 bi6Var3 = di6Var2.p;
            i3 = bi6Var3.b;
            int i13 = bi6Var3.d;
            int i14 = bi6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            di6Var2.m1(zh6Var.b, zh6Var.c);
            bi6 bi6Var4 = di6Var2.p;
            bi6Var4.h = g;
            bi6Var4.d += bi6Var4.e;
            di6Var2.G0(em2Var2, bi6Var4, sp9Var2, false);
            bi6 bi6Var5 = di6Var2.p;
            i2 = bi6Var5.b;
            int i15 = bi6Var5.c;
            if (i15 > 0) {
                di6Var2.n1(i13, i3);
                bi6 bi6Var6 = di6Var2.p;
                bi6Var6.h = i15;
                di6Var2.G0(em2Var2, bi6Var6, sp9Var2, false);
                i3 = di6Var2.p.b;
            }
        } else {
            di6Var2.m1(i12, zh6Var.c);
            bi6 bi6Var7 = di6Var2.p;
            bi6Var7.h = g;
            di6Var2.G0(em2Var2, bi6Var7, sp9Var2, false);
            bi6 bi6Var8 = di6Var2.p;
            i2 = bi6Var8.b;
            int i16 = bi6Var8.d;
            int i17 = bi6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            di6Var2.n1(zh6Var.b, zh6Var.c);
            bi6 bi6Var9 = di6Var2.p;
            bi6Var9.h = j2;
            bi6Var9.d += bi6Var9.e;
            di6Var2.G0(em2Var2, bi6Var9, sp9Var2, false);
            bi6 bi6Var10 = di6Var2.p;
            i3 = bi6Var10.b;
            int i18 = bi6Var10.c;
            if (i18 > 0) {
                di6Var2.m1(i16, i2);
                bi6 bi6Var11 = di6Var2.p;
                bi6Var11.h = i18;
                di6Var2.G0(em2Var2, bi6Var11, sp9Var2, false);
                i2 = di6Var2.p.b;
            }
        }
        if (di6Var2.r() > 0) {
            if (di6Var2.v ^ di6Var2.w) {
                int R02 = di6Var2.R0(i2, em2Var2, sp9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = di6Var2.S0(i4, em2Var2, sp9Var2, false);
            } else {
                int S0 = di6Var2.S0(i3, em2Var2, sp9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = di6Var2.R0(i5, em2Var2, sp9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (sp9Var2.k && di6Var2.r() != 0 && !sp9Var2.g && di6Var2.x0()) {
            List list2 = (List) em2Var2.f;
            int size = list2.size();
            int G = gp9.G(di6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                vp9 vp9Var = (vp9) list2.get(i19);
                boolean j3 = vp9Var.j();
                View view3 = vp9Var.a;
                if (!j3) {
                    boolean z13 = vp9Var.c() < G ? true : z;
                    boolean z14 = di6Var2.v;
                    uw2 uw2Var10 = di6Var2.q;
                    if (z13 != z14) {
                        i20 += uw2Var10.b(view3);
                    } else {
                        i21 += uw2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            di6Var2.p.k = list2;
            if (i20 > 0) {
                di6Var2.n1(gp9.G(di6Var2.U0()), i3);
                bi6 bi6Var12 = di6Var2.p;
                bi6Var12.h = i20;
                r5 = 0;
                bi6Var12.c = 0;
                bi6Var12.a(null);
                di6Var2.G0(em2Var2, di6Var2.p, sp9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                di6Var2.m1(gp9.G(di6Var2.T0()), i2);
                bi6 bi6Var13 = di6Var2.p;
                bi6Var13.h = i21;
                bi6Var13.c = r5;
                list = null;
                bi6Var13.a(null);
                di6Var2.G0(em2Var2, di6Var2.p, sp9Var2, r5);
            } else {
                list = null;
            }
            di6Var2.p.k = list;
        }
        if (sp9Var2.g) {
            zh6Var.c();
        } else {
            uw2 uw2Var11 = di6Var2.q;
            uw2Var11.a = uw2Var11.k();
        }
        di6Var2.s = di6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = gp9.G(view);
        int G2 = gp9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        uw2 uw2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, uw2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, uw2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, uw2Var.d(view2));
        } else {
            g1(G2, uw2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // gp9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // gp9
    public void b0(sp9 sp9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(em2 em2Var, bi6 bi6Var) {
        vp9 W;
        vp9 W2;
        if (!bi6Var.a || bi6Var.l) {
            return;
        }
        int i = bi6Var.g;
        int i2 = bi6Var.i;
        if (bi6Var.f != -1) {
            d1(em2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(em2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(em2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(em2 em2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, em2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, em2Var);
                }
            }
        }
    }

    @Override // gp9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // gp9
    public final ci6 d0() {
        ci6 ci6Var = this.B;
        if (ci6Var != null) {
            ci6 ci6Var2 = new ci6();
            ci6Var2.a = ci6Var.a;
            ci6Var2.b = ci6Var.b;
            ci6Var2.c = ci6Var.c;
            return ci6Var2;
        }
        ci6 ci6Var3 = new ci6();
        if (r() <= 0) {
            ci6Var3.a = -1;
            return ci6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        ci6Var3.c = z;
        if (z) {
            View T0 = T0();
            ci6Var3.b = this.q.f() - this.q.a(T0);
            ci6Var3.a = ((hp9) T0.getLayoutParams()).a();
            return ci6Var3;
        }
        View U0 = U0();
        ci6Var3.a = gp9.G(U0);
        ci6Var3.b = this.q.d(U0) - this.q.j();
        return ci6Var3;
    }

    public void d1(em2 em2Var, int i, int i2) {
        vp9 W;
        vp9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(em2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(em2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // gp9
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

    public final int f1(int i, em2 em2Var, sp9 sp9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, sp9Var);
        bi6 bi6Var = this.p;
        int G0 = G0(em2Var, bi6Var, sp9Var, false) + bi6Var.g;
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

    @Override // gp9
    public int h(sp9 sp9Var) {
        return B0(sp9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        ci6 ci6Var = this.B;
        if (ci6Var != null) {
            ci6Var.a = -1;
        }
        k0();
    }

    @Override // gp9
    public int i(sp9 sp9Var) {
        return C0(sp9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        wa8 wa8Var;
        if (i != 0 && i != 1) {
            wo6.j(dg9.m(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                wa8Var = new wa8(this, (byte) 0);
            } else {
                if (i != 1) {
                    wo6.j("invalid orientation");
                    return;
                }
                wa8Var = new wa8(this, (byte) 1);
            }
            this.q = wa8Var;
            this.C.a = wa8Var;
            this.o = i;
            k0();
        }
    }

    @Override // gp9
    public int j(sp9 sp9Var) {
        return A0(sp9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // gp9
    public int k(sp9 sp9Var) {
        return B0(sp9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // gp9
    public int l(sp9 sp9Var) {
        return C0(sp9Var);
    }

    @Override // gp9
    public int l0(int i, em2 em2Var, sp9 sp9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, em2Var, sp9Var);
    }

    public final void l1(int i, int i2, boolean z, sp9 sp9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(sp9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        bi6 bi6Var = this.p;
        int i3 = z2 ? max2 : max;
        bi6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        bi6Var.i = max;
        if (z2) {
            bi6Var.h = this.q.g() + i3;
            View T0 = T0();
            bi6 bi6Var2 = this.p;
            bi6Var2.e = this.v ? -1 : 1;
            int G = gp9.G(T0);
            bi6 bi6Var3 = this.p;
            bi6Var2.d = G + bi6Var3.e;
            bi6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            bi6 bi6Var4 = this.p;
            bi6Var4.h = this.q.j() + bi6Var4.h;
            bi6 bi6Var5 = this.p;
            bi6Var5.e = this.v ? 1 : -1;
            int G2 = gp9.G(U0);
            bi6 bi6Var6 = this.p;
            bi6Var5.d = G2 + bi6Var6.e;
            bi6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        bi6 bi6Var7 = this.p;
        bi6Var7.c = i2;
        if (z) {
            bi6Var7.c = i2 - j;
        }
        bi6Var7.g = j;
    }

    @Override // gp9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        ci6 ci6Var = this.B;
        if (ci6Var != null) {
            ci6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        bi6 bi6Var = this.p;
        bi6Var.e = this.v ? -1 : 1;
        bi6Var.d = i;
        bi6Var.f = 1;
        bi6Var.b = i2;
        bi6Var.g = TLObject.FLAG_31;
    }

    @Override // gp9
    public int n0(int i, em2 em2Var, sp9 sp9Var) {
        if (this.o) {
            return f1(i, em2Var, sp9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        bi6 bi6Var = this.p;
        bi6Var.d = i;
        bi6Var.e = this.v ? 1 : -1;
        bi6Var.f = -1;
        bi6Var.b = i2;
        bi6Var.g = TLObject.FLAG_31;
    }

    @Override // gp9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(sp9 sp9Var, int[] iArr) {
        int i;
        int V0 = V0(sp9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(sp9 sp9Var, bi6 bi6Var, rp rpVar) {
        int i = bi6Var.d;
        if (i < 0 || i >= sp9Var.b()) {
            return;
        }
        rpVar.b(i, Math.max(0, bi6Var.g));
    }

    public di6() {
        this(1, false);
    }

    public void Z0(em2 em2Var, sp9 sp9Var, zh6 zh6Var, int i) {
    }
}
