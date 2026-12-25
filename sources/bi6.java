// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class bi6 extends go9 {
    public int A;
    public ai6 B;
    public final xh6 C;
    public final yh6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public zh6 p;
    public sw2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public bi6(int i, boolean z) {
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
        xh6 xh6Var = new xh6();
        xh6Var.c();
        this.C = xh6Var;
        this.D = new yh6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(so9 so9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        sw2 sw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || so9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((ho9) J0.getLayoutParams()).a() - ((ho9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(sw2Var.k(), sw2Var.a(I0) - sw2Var.d(J0));
    }

    public final int B0(so9 so9Var) {
        if (r() != 0) {
            F0();
            sw2 sw2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && so9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (so9Var.b() - Math.max(((ho9) J0.getLayoutParams()).a(), ((ho9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((ho9) J0.getLayoutParams()).a(), ((ho9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(sw2Var.a(I0) - sw2Var.d(J0)) / (Math.abs(((ho9) J0.getLayoutParams()).a() - ((ho9) I0.getLayoutParams()).a()) + 1))) + (sw2Var.j() - sw2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(so9 so9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        sw2 sw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || so9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return so9Var.b();
        }
        return (int) (((sw2Var.a(I0) - sw2Var.d(J0)) / (Math.abs(((ho9) J0.getLayoutParams()).a() - ((ho9) I0.getLayoutParams()).a()) + 1)) * so9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < go9.G(q(0))) != this.v ? -1 : 1;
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
            zh6 zh6Var = new zh6();
            zh6Var.a = true;
            zh6Var.h = 0;
            zh6Var.i = 0;
            zh6Var.k = null;
            this.p = zh6Var;
        }
    }

    public final int G0(cm2 cm2Var, zh6 zh6Var, so9 so9Var, boolean z) {
        int i = zh6Var.c;
        int i2 = zh6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                zh6Var.g = i2 + i;
            }
            b1(cm2Var, zh6Var);
        }
        int i3 = zh6Var.c + zh6Var.h;
        while (true) {
            if ((!zh6Var.l && i3 <= 0) || !zh6Var.b(so9Var)) {
                break;
            }
            yh6 yh6Var = this.D;
            yh6Var.a = 0;
            yh6Var.b = false;
            yh6Var.c = false;
            yh6Var.d = false;
            Y0(cm2Var, so9Var, zh6Var, yh6Var);
            if (!yh6Var.b) {
                int i4 = zh6Var.b;
                int i5 = yh6Var.a;
                zh6Var.b = (zh6Var.f * i5) + i4;
                if (!yh6Var.c || zh6Var.k != null || !so9Var.g) {
                    zh6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = zh6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    zh6Var.g = i7;
                    int i8 = zh6Var.c;
                    if (i8 < 0) {
                        zh6Var.g = i7 + i8;
                    }
                    b1(cm2Var, zh6Var);
                }
                if (z && yh6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - zh6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ho9) O0.getLayoutParams()).a();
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
        return ((ho9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ho9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((ho9) O0.getLayoutParams()).a();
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
        int i3 = v28.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(cm2 cm2Var, so9 so9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = go9.G(q);
            if (G >= 0 && G < i3) {
                if (((ho9) q.getLayoutParams()).a.j()) {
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

    @Override // go9
    public View Q(View view, int i, cm2 cm2Var, so9 so9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, so9Var);
            zh6 zh6Var = this.p;
            zh6Var.g = TLObject.FLAG_31;
            zh6Var.a = false;
            G0(cm2Var, zh6Var, so9Var, true);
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

    public final int R0(int i, cm2 cm2Var, so9 so9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, cm2Var, so9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, cm2 cm2Var, so9 so9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, cm2Var, so9Var);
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

    public int V0(so9 so9Var) {
        if (so9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = b3d.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(cm2 cm2Var, so9 so9Var, zh6 zh6Var, yh6 yh6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = zh6Var.c(cm2Var);
        if (c == null) {
            yh6Var.b = true;
            return;
        }
        ho9 ho9Var = (ho9) c.getLayoutParams();
        List list = zh6Var.k;
        boolean z = this.v;
        int i5 = zh6Var.f;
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
        yh6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = zh6Var.f;
            i3 = zh6Var.b;
            int i7 = yh6Var.a;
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
            int i9 = zh6Var.f;
            int i10 = zh6Var.b;
            int i11 = yh6Var.a;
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
        go9.N(c, i2, i3, i4, i);
        if (ho9Var.a.j() || ho9Var.a.m()) {
            yh6Var.c = true;
        }
        yh6Var.d = c.hasFocusable();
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
    @Override // go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(cm2 cm2Var, so9 so9Var) {
        View view;
        cm2 cm2Var2;
        View view2;
        View P0;
        bi6 bi6Var;
        int i;
        int d;
        bi6 bi6Var2;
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
        bi6 bi6Var3 = this;
        so9 so9Var2 = so9Var;
        int i9 = -1;
        if (!(bi6Var3.B == null && bi6Var3.y == -1) && so9Var2.b() == 0) {
            f0(cm2Var);
            return;
        }
        ai6 ai6Var = bi6Var3.B;
        if (ai6Var != null && (i8 = ai6Var.a) >= 0) {
            bi6Var3.y = i8;
        }
        bi6Var3.F0();
        boolean z = false;
        bi6Var3.p.a = false;
        bi6Var3.e1();
        RecyclerView recyclerView = bi6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) bi6Var3.a.d).contains(view)) {
            view = null;
        }
        xh6 xh6Var = bi6Var3.C;
        if (xh6Var.e && bi6Var3.y == -1 && bi6Var3.B == null) {
            if (view != null && (bi6Var3.q.d(view) >= bi6Var3.q.f() || bi6Var3.q.a(view) <= bi6Var3.q.j())) {
                xh6Var.b(((ho9) view.getLayoutParams()).a(), view);
            }
            cm2Var2 = cm2Var;
            bi6Var2 = bi6Var3;
        } else {
            xh6Var.c();
            xh6Var.d = bi6Var3.v ^ bi6Var3.w;
            if (!so9Var2.g && (i = bi6Var3.y) != -1) {
                if (i < 0 || i >= so9Var2.b()) {
                    bi6Var3.y = -1;
                    bi6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = bi6Var3.y;
                    xh6Var.b = i10;
                    ai6 ai6Var2 = bi6Var3.B;
                    if (ai6Var2 != null && ai6Var2.a >= 0) {
                        boolean z2 = ai6Var2.c;
                        xh6Var.d = z2;
                        sw2 sw2Var = bi6Var3.q;
                        if (z2) {
                            xh6Var.c = sw2Var.f() - bi6Var3.B.b;
                        } else {
                            xh6Var.c = sw2Var.j() + bi6Var3.B.b;
                        }
                    } else if (bi6Var3.A == Integer.MIN_VALUE) {
                        View m2 = bi6Var3.m(i10);
                        if (m2 == null) {
                            if (bi6Var3.r() > 0) {
                                xh6Var.d = (bi6Var3.y < go9.G(bi6Var3.q(0))) == bi6Var3.z;
                            }
                            xh6Var.a();
                        } else if (bi6Var3.q.b(m2) > bi6Var3.q.k()) {
                            xh6Var.a();
                        } else {
                            int d3 = bi6Var3.q.d(m2) - bi6Var3.q.j();
                            sw2 sw2Var2 = bi6Var3.q;
                            if (d3 < 0) {
                                xh6Var.c = sw2Var2.j();
                                xh6Var.d = false;
                            } else if (sw2Var2.f() - bi6Var3.q.a(m2) < 0) {
                                xh6Var.c = bi6Var3.q.f();
                                xh6Var.d = true;
                            } else {
                                boolean z3 = xh6Var.d;
                                sw2 sw2Var3 = bi6Var3.q;
                                if (z3) {
                                    int a = sw2Var3.a(m2);
                                    sw2 sw2Var4 = bi6Var3.q;
                                    d = (Integer.MIN_VALUE == sw2Var4.a ? 0 : sw2Var4.k() - sw2Var4.a) + a;
                                } else {
                                    d = sw2Var3.d(m2);
                                }
                                xh6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = bi6Var3.z;
                        xh6Var.d = z4;
                        sw2 sw2Var5 = bi6Var3.q;
                        if (z4) {
                            xh6Var.c = sw2Var5.f() - bi6Var3.A;
                        } else {
                            xh6Var.c = sw2Var5.j() + bi6Var3.A;
                        }
                    }
                    cm2Var2 = cm2Var;
                    bi6Var = bi6Var3;
                    xh6Var.e = true;
                    bi6Var2 = bi6Var;
                }
            }
            if (bi6Var3.r() != 0) {
                RecyclerView recyclerView2 = bi6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) bi6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    ho9 ho9Var = (ho9) view2.getLayoutParams();
                    if (!ho9Var.a.j() && ho9Var.a() >= 0 && ho9Var.a() < so9Var2.b()) {
                        xh6Var.b(((ho9) view2.getLayoutParams()).a(), view2);
                        cm2Var2 = cm2Var;
                        bi6Var = bi6Var3;
                        xh6Var.e = true;
                        bi6Var2 = bi6Var;
                    }
                }
                if (bi6Var3.s == bi6Var3.w) {
                    boolean z5 = xh6Var.d;
                    boolean z6 = bi6Var3.v;
                    if (z5) {
                        P0 = z6 ? bi6Var3.P0(cm2Var, so9Var2, 0, bi6Var3.r(), so9Var2.b()) : P0(cm2Var, so9Var, r() - 1, -1, so9Var.b());
                        bi6Var3 = this;
                        cm2Var2 = cm2Var;
                        so9Var2 = so9Var;
                    } else if (z6) {
                        bi6 bi6Var4 = this;
                        cm2Var2 = cm2Var;
                        so9Var2 = so9Var;
                        P0 = bi6Var4.P0(cm2Var2, so9Var2, r() - 1, -1, so9Var.b());
                        bi6Var3 = bi6Var4;
                    } else {
                        bi6 bi6Var5 = this;
                        cm2Var2 = cm2Var;
                        so9Var2 = so9Var;
                        P0 = bi6Var5.P0(cm2Var2, so9Var2, 0, r(), so9Var.b());
                        bi6Var3 = bi6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((ho9) P0.getLayoutParams()).a();
                        boolean z7 = xh6Var.d;
                        sw2 sw2Var6 = xh6Var.a;
                        if (z7) {
                            int a3 = sw2Var6.a(P0);
                            sw2 sw2Var7 = xh6Var.a;
                            xh6Var.c = (Integer.MIN_VALUE == sw2Var7.a ? 0 : sw2Var7.k() - sw2Var7.a) + a3;
                        } else {
                            xh6Var.c = sw2Var6.d(P0);
                        }
                        xh6Var.b = a2;
                        bi6Var = bi6Var3;
                        if (!so9Var2.g) {
                            boolean x0 = bi6Var3.x0();
                            bi6Var = bi6Var3;
                            if (x0) {
                                if (bi6Var3.q.d(P0) < bi6Var3.q.f()) {
                                    int a4 = bi6Var3.q.a(P0);
                                    int j = bi6Var3.q.j();
                                    bi6Var = bi6Var3;
                                }
                                boolean z8 = xh6Var.d;
                                sw2 sw2Var8 = bi6Var3.q;
                                xh6Var.c = z8 ? sw2Var8.f() : sw2Var8.j();
                                bi6Var = bi6Var3;
                            }
                        }
                        xh6Var.e = true;
                        bi6Var2 = bi6Var;
                    }
                    xh6Var.a();
                    xh6Var.b = !bi6Var3.w ? so9Var2.b() - 1 : bi6Var3.Q0();
                    bi6Var = bi6Var3;
                    xh6Var.e = true;
                    bi6Var2 = bi6Var;
                }
            }
            cm2Var2 = cm2Var;
            xh6Var.a();
            xh6Var.b = !bi6Var3.w ? so9Var2.b() - 1 : bi6Var3.Q0();
            bi6Var = bi6Var3;
            xh6Var.e = true;
            bi6Var2 = bi6Var;
        }
        zh6 zh6Var = bi6Var2.p;
        zh6Var.f = zh6Var.j >= 0 ? 1 : -1;
        int[] iArr = bi6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        bi6Var2.y0(so9Var2, iArr);
        int j2 = bi6Var2.q.j() + Math.max(0, iArr[0]);
        int g = bi6Var2.q.g() + Math.max(0, iArr[1]);
        if (so9Var2.g && (i6 = bi6Var2.y) != -1 && bi6Var2.A != Integer.MIN_VALUE && (m = bi6Var2.m(i6)) != null) {
            boolean z9 = bi6Var2.z;
            sw2 sw2Var9 = bi6Var2.q;
            if (z9) {
                i7 = sw2Var9.f() - bi6Var2.q.a(m);
                d2 = bi6Var2.A;
            } else {
                d2 = sw2Var9.d(m) - bi6Var2.q.j();
                i7 = bi6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = xh6Var.d;
        boolean z11 = bi6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        bi6Var2.Z0(cm2Var2, so9Var2, xh6Var, i9);
        for (int r = bi6Var2.r() - 1; r >= 0; r--) {
            View q = bi6Var2.q(r);
            vo9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || bi6Var2.b.x.b) {
                    bi6Var2.q(r);
                    bi6Var2.a.t(r);
                    cm2Var2.j(q);
                    bi6Var2.b.f.B(X);
                } else {
                    bi6Var2.i0(r);
                    cm2Var2.i(X);
                }
            }
        }
        bi6Var2.p.l = bi6Var2.q.h() == 0 && bi6Var2.q.e() == 0;
        bi6Var2.p.getClass();
        bi6Var2.p.i = 0;
        boolean z12 = xh6Var.d;
        int i12 = xh6Var.b;
        if (z12) {
            bi6Var2.n1(i12, xh6Var.c);
            zh6 zh6Var2 = bi6Var2.p;
            zh6Var2.h = j2;
            bi6Var2.G0(cm2Var2, zh6Var2, so9Var2, false);
            zh6 zh6Var3 = bi6Var2.p;
            i3 = zh6Var3.b;
            int i13 = zh6Var3.d;
            int i14 = zh6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            bi6Var2.m1(xh6Var.b, xh6Var.c);
            zh6 zh6Var4 = bi6Var2.p;
            zh6Var4.h = g;
            zh6Var4.d += zh6Var4.e;
            bi6Var2.G0(cm2Var2, zh6Var4, so9Var2, false);
            zh6 zh6Var5 = bi6Var2.p;
            i2 = zh6Var5.b;
            int i15 = zh6Var5.c;
            if (i15 > 0) {
                bi6Var2.n1(i13, i3);
                zh6 zh6Var6 = bi6Var2.p;
                zh6Var6.h = i15;
                bi6Var2.G0(cm2Var2, zh6Var6, so9Var2, false);
                i3 = bi6Var2.p.b;
            }
        } else {
            bi6Var2.m1(i12, xh6Var.c);
            zh6 zh6Var7 = bi6Var2.p;
            zh6Var7.h = g;
            bi6Var2.G0(cm2Var2, zh6Var7, so9Var2, false);
            zh6 zh6Var8 = bi6Var2.p;
            i2 = zh6Var8.b;
            int i16 = zh6Var8.d;
            int i17 = zh6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            bi6Var2.n1(xh6Var.b, xh6Var.c);
            zh6 zh6Var9 = bi6Var2.p;
            zh6Var9.h = j2;
            zh6Var9.d += zh6Var9.e;
            bi6Var2.G0(cm2Var2, zh6Var9, so9Var2, false);
            zh6 zh6Var10 = bi6Var2.p;
            i3 = zh6Var10.b;
            int i18 = zh6Var10.c;
            if (i18 > 0) {
                bi6Var2.m1(i16, i2);
                zh6 zh6Var11 = bi6Var2.p;
                zh6Var11.h = i18;
                bi6Var2.G0(cm2Var2, zh6Var11, so9Var2, false);
                i2 = bi6Var2.p.b;
            }
        }
        if (bi6Var2.r() > 0) {
            if (bi6Var2.v ^ bi6Var2.w) {
                int R02 = bi6Var2.R0(i2, cm2Var2, so9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = bi6Var2.S0(i4, cm2Var2, so9Var2, false);
            } else {
                int S0 = bi6Var2.S0(i3, cm2Var2, so9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = bi6Var2.R0(i5, cm2Var2, so9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (so9Var2.k && bi6Var2.r() != 0 && !so9Var2.g && bi6Var2.x0()) {
            List list2 = (List) cm2Var2.f;
            int size = list2.size();
            int G = go9.G(bi6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                vo9 vo9Var = (vo9) list2.get(i19);
                boolean j3 = vo9Var.j();
                View view3 = vo9Var.a;
                if (!j3) {
                    boolean z13 = vo9Var.c() < G ? true : z;
                    boolean z14 = bi6Var2.v;
                    sw2 sw2Var10 = bi6Var2.q;
                    if (z13 != z14) {
                        i20 += sw2Var10.b(view3);
                    } else {
                        i21 += sw2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            bi6Var2.p.k = list2;
            if (i20 > 0) {
                bi6Var2.n1(go9.G(bi6Var2.U0()), i3);
                zh6 zh6Var12 = bi6Var2.p;
                zh6Var12.h = i20;
                r5 = 0;
                zh6Var12.c = 0;
                zh6Var12.a(null);
                bi6Var2.G0(cm2Var2, bi6Var2.p, so9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                bi6Var2.m1(go9.G(bi6Var2.T0()), i2);
                zh6 zh6Var13 = bi6Var2.p;
                zh6Var13.h = i21;
                zh6Var13.c = r5;
                list = null;
                zh6Var13.a(null);
                bi6Var2.G0(cm2Var2, bi6Var2.p, so9Var2, r5);
            } else {
                list = null;
            }
            bi6Var2.p.k = list;
        }
        if (so9Var2.g) {
            xh6Var.c();
        } else {
            sw2 sw2Var11 = bi6Var2.q;
            sw2Var11.a = sw2Var11.k();
        }
        bi6Var2.s = bi6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = go9.G(view);
        int G2 = go9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        sw2 sw2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, sw2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, sw2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, sw2Var.d(view2));
        } else {
            g1(G2, sw2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // go9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // go9
    public void b0(so9 so9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(cm2 cm2Var, zh6 zh6Var) {
        vo9 W;
        vo9 W2;
        if (!zh6Var.a || zh6Var.l) {
            return;
        }
        int i = zh6Var.g;
        int i2 = zh6Var.i;
        if (zh6Var.f != -1) {
            d1(cm2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(cm2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(cm2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(cm2 cm2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, cm2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, cm2Var);
                }
            }
        }
    }

    @Override // go9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // go9
    public final ai6 d0() {
        ai6 ai6Var = this.B;
        if (ai6Var != null) {
            ai6 ai6Var2 = new ai6();
            ai6Var2.a = ai6Var.a;
            ai6Var2.b = ai6Var.b;
            ai6Var2.c = ai6Var.c;
            return ai6Var2;
        }
        ai6 ai6Var3 = new ai6();
        if (r() <= 0) {
            ai6Var3.a = -1;
            return ai6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        ai6Var3.c = z;
        if (z) {
            View T0 = T0();
            ai6Var3.b = this.q.f() - this.q.a(T0);
            ai6Var3.a = ((ho9) T0.getLayoutParams()).a();
            return ai6Var3;
        }
        View U0 = U0();
        ai6Var3.a = go9.G(U0);
        ai6Var3.b = this.q.d(U0) - this.q.j();
        return ai6Var3;
    }

    public void d1(cm2 cm2Var, int i, int i2) {
        vo9 W;
        vo9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(cm2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(cm2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // go9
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

    public final int f1(int i, cm2 cm2Var, so9 so9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, so9Var);
        zh6 zh6Var = this.p;
        int G0 = G0(cm2Var, zh6Var, so9Var, false) + zh6Var.g;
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

    @Override // go9
    public int h(so9 so9Var) {
        return B0(so9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        ai6 ai6Var = this.B;
        if (ai6Var != null) {
            ai6Var.a = -1;
        }
        k0();
    }

    @Override // go9
    public int i(so9 so9Var) {
        return C0(so9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        z98 z98Var;
        if (i != 0 && i != 1) {
            to6.k(bxb.i(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                z98Var = new z98(this, (byte) 0);
            } else {
                if (i != 1) {
                    to6.k("invalid orientation");
                    return;
                }
                z98Var = new z98(this, (byte) 1);
            }
            this.q = z98Var;
            this.C.a = z98Var;
            this.o = i;
            k0();
        }
    }

    @Override // go9
    public int j(so9 so9Var) {
        return A0(so9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // go9
    public int k(so9 so9Var) {
        return B0(so9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // go9
    public int l(so9 so9Var) {
        return C0(so9Var);
    }

    @Override // go9
    public int l0(int i, cm2 cm2Var, so9 so9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, cm2Var, so9Var);
    }

    public final void l1(int i, int i2, boolean z, so9 so9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(so9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        zh6 zh6Var = this.p;
        int i3 = z2 ? max2 : max;
        zh6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        zh6Var.i = max;
        if (z2) {
            zh6Var.h = this.q.g() + i3;
            View T0 = T0();
            zh6 zh6Var2 = this.p;
            zh6Var2.e = this.v ? -1 : 1;
            int G = go9.G(T0);
            zh6 zh6Var3 = this.p;
            zh6Var2.d = G + zh6Var3.e;
            zh6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            zh6 zh6Var4 = this.p;
            zh6Var4.h = this.q.j() + zh6Var4.h;
            zh6 zh6Var5 = this.p;
            zh6Var5.e = this.v ? 1 : -1;
            int G2 = go9.G(U0);
            zh6 zh6Var6 = this.p;
            zh6Var5.d = G2 + zh6Var6.e;
            zh6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        zh6 zh6Var7 = this.p;
        zh6Var7.c = i2;
        if (z) {
            zh6Var7.c = i2 - j;
        }
        zh6Var7.g = j;
    }

    @Override // go9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        ai6 ai6Var = this.B;
        if (ai6Var != null) {
            ai6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        zh6 zh6Var = this.p;
        zh6Var.e = this.v ? -1 : 1;
        zh6Var.d = i;
        zh6Var.f = 1;
        zh6Var.b = i2;
        zh6Var.g = TLObject.FLAG_31;
    }

    @Override // go9
    public int n0(int i, cm2 cm2Var, so9 so9Var) {
        if (this.o) {
            return f1(i, cm2Var, so9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        zh6 zh6Var = this.p;
        zh6Var.d = i;
        zh6Var.e = this.v ? 1 : -1;
        zh6Var.f = -1;
        zh6Var.b = i2;
        zh6Var.g = TLObject.FLAG_31;
    }

    @Override // go9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(so9 so9Var, int[] iArr) {
        int i;
        int V0 = V0(so9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(so9 so9Var, zh6 zh6Var, rp rpVar) {
        int i = zh6Var.d;
        if (i < 0 || i >= so9Var.b()) {
            return;
        }
        rpVar.b(i, Math.max(0, zh6Var.g));
    }

    public bi6() {
        this(1, false);
    }

    public void Z0(cm2 cm2Var, so9 so9Var, xh6 xh6Var, int i) {
    }
}
