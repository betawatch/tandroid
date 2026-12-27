// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qv8 implements ble {
    public final int a;
    public r06 b;
    public bx4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public yke h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ tv8 k;

    public qv8(tv8 tv8Var, Context context) {
        this.k = tv8Var;
        this.a = ufe.Q(context) ? 1 : 5;
        uv4 uv4Var = r06.b;
        this.b = up9.e;
        this.f = -9223372036854775807L;
        this.h = yke.F;
        this.i = tv8.B;
    }

    @Override // ble
    public final Surface a() {
        v2h.q(this.j);
        eje ejeVar = this.k.p;
        ejeVar.getClass();
        return ejeVar.j(0);
    }

    @Override // ble
    public final void b() {
        long j = this.f;
        tv8 tv8Var = this.k;
        tv8Var.x = j;
        if (tv8Var.w >= j) {
            tv8Var.e.b();
            tv8Var.y = true;
        }
    }

    @Override // ble
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        tv8 tv8Var = this.k;
        return tv8Var.u == 0 && tv8Var.y && tv8Var.e.c();
    }

    @Override // ble
    public final void d() {
        if (this.j) {
            tv8 tv8Var = this.k;
            long j = tv8Var.w;
            tv8Var.b(false);
            eje ejeVar = tv8Var.p;
            ejeVar.getClass();
            ejeVar.d();
            tv8Var.w = j;
        }
    }

    @Override // ble
    public final void e(float f) {
        tv8 tv8Var = this.k;
        tv8Var.j.c(f);
        tv8Var.e.e(f);
    }

    @Override // ble
    public final void f(Surface surface, x4b x4bVar) {
        tv8 tv8Var = this.k;
        Pair pair = tv8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((x4b) tv8Var.t.second).equals(x4bVar)) {
            return;
        }
        tv8Var.t = Pair.create(surface, x4bVar);
        tv8Var.d(surface, x4bVar.a, x4bVar.b);
    }

    @Override // ble
    public final boolean g(long j, zke zkeVar) {
        int i;
        v2h.q(this.j);
        long j2 = j + this.e;
        tv8 tv8Var = this.k;
        wie wieVar = tv8Var.j;
        long j3 = wieVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * wieVar.c) + wieVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = tv8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((d07) zkeVar).b();
                return true;
            }
        }
        int i2 = tv8Var.z;
        if (i2 != -1 && i2 == tv8Var.A) {
            eje ejeVar = tv8Var.p;
            ejeVar.getClass();
            if (ejeVar.g(0) < this.a) {
                eje ejeVar2 = tv8Var.p;
                ejeVar2.getClass();
                if (ejeVar2.f(0)) {
                    this.f = j2;
                    ((d07) zkeVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ble
    public final void h() {
        tv8 tv8Var = this.k;
        if (tv8Var.d) {
            tv8Var.e.h();
        }
    }

    @Override // ble
    public final void i() {
        tv8 tv8Var = this.k;
        if (tv8Var.d) {
            tv8Var.e.i();
        }
    }

    @Override // ble
    public final void j(al3 al3Var) {
        this.h = al3Var;
        this.i = bv3.a;
    }

    @Override // ble
    public final void k(long j) {
        this.e = j;
    }

    @Override // ble
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override // ble
    public final void m() {
        x4b x4bVar = x4b.c;
        int i = x4bVar.a;
        int i2 = x4bVar.b;
        tv8 tv8Var = this.k;
        tv8Var.d(null, i, i2);
        tv8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // ble
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(bx4 bx4Var) {
        Pair pair;
        v2h.q(!this.j);
        tv8 tv8Var = this.k;
        uj3 uj3Var = tv8Var.e;
        v2h.q(tv8Var.v == 0);
        kq2 kq2Var = bx4Var.L;
        if (kq2Var == null || !kq2Var.f()) {
            kq2Var = kq2.h;
        }
        int i = kq2Var.c;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && qkf.s()) {
                            jq2 a = kq2Var.a();
                            a.c = 6;
                            kq2Var = a.a();
                            kq2 kq2Var2 = kq2Var;
                            rzb rzbVar = tv8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            tzb a2 = rzbVar.a(myLooper, null);
                            tv8Var.o = a2;
                            eje a3 = tv8Var.b.a(tv8Var.a, kq2Var2, tv8Var, new qd4(a2, (byte) 0), 0L, false);
                            tv8Var.p = a3;
                            a3.h(tv8Var.n);
                            tv8Var.p.m(tv8Var.m);
                            tv8Var.p.e();
                            pair = tv8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                x4b x4bVar = (x4b) pair.second;
                                tv8Var.d(surface, x4bVar.a, x4bVar.b);
                            }
                            uj3Var.getClass();
                            jc5 jc5Var = new jc5(tv8Var, (byte) 19);
                            tzb tzbVar = tv8Var.o;
                            Objects.requireNonNull(tzbVar);
                            qd4 qd4Var = new qd4(tzbVar, (byte) 1);
                            uj3Var.i = jc5Var;
                            uj3Var.j = qd4Var;
                            tv8Var.v = (byte) 1;
                            eje ejeVar = tv8Var.p;
                            ejeVar.getClass();
                            ejeVar.i(0);
                            tv8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (p95 e) {
                        throw new ale(e, bx4Var);
                    }
                }
                eje ejeVar2 = tv8Var.p;
                ejeVar2.getClass();
                ejeVar2.i(0);
                tv8Var.A++;
                this.j = true;
                return true;
            } catch (lie e2) {
                throw new ale(e2, bx4Var);
            }
            eje a32 = tv8Var.b.a(tv8Var.a, kq2Var2, tv8Var, new qd4(a2, (byte) 0), 0L, false);
            tv8Var.p = a32;
            a32.h(tv8Var.n);
            tv8Var.p.m(tv8Var.m);
            tv8Var.p.e();
            pair = tv8Var.t;
            if (pair != null) {
            }
            uj3Var.getClass();
            jc5 jc5Var2 = new jc5(tv8Var, (byte) 19);
            tzb tzbVar2 = tv8Var.o;
            Objects.requireNonNull(tzbVar2);
            qd4 qd4Var2 = new qd4(tzbVar2, (byte) 1);
            uj3Var.i = jc5Var2;
            uj3Var.j = qd4Var2;
            tv8Var.v = (byte) 1;
        } catch (lie e3) {
            throw new ale(e3, bx4Var);
        }
        if (!(i == 6 ? qkf.s() : i == 7 ? qkf.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            flf.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            kq2Var = kq2.h;
        } else if (i == 2 || i == 10) {
            kq2Var = kq2.h;
        }
        kq2 kq2Var22 = kq2Var;
        rzb rzbVar2 = tv8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        tzb a22 = rzbVar2.a(myLooper2, null);
        tv8Var.o = a22;
    }

    @Override // ble
    public final void o(boolean z) {
        boolean z2 = this.j;
        tv8 tv8Var = this.k;
        if (z2) {
            eje ejeVar = tv8Var.p;
            ejeVar.getClass();
            ejeVar.flush();
        }
        this.f = -9223372036854775807L;
        tv8Var.b(z);
    }

    @Override // ble
    public final void p(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = r06.q(list);
        bx4 bx4Var = this.c;
        if (bx4Var != null) {
            x(bx4Var);
        }
    }

    @Override // ble
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override // ble
    public final void r(boolean z) {
        tv8 tv8Var = this.k;
        if (tv8Var.d) {
            tv8Var.e.r(z);
        }
    }

    @Override // ble
    public final void release() {
        tv8 tv8Var = this.k;
        if (tv8Var.v == 2) {
            return;
        }
        tzb tzbVar = tv8Var.o;
        if (tzbVar != null) {
            tzbVar.h();
        }
        eje ejeVar = tv8Var.p;
        if (ejeVar != null) {
            ejeVar.release();
        }
        tv8Var.t = null;
        tv8Var.v = (byte) 2;
    }

    @Override // ble
    public final boolean s(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        tv8 tv8Var = this.k;
        uj3 uj3Var = tv8Var.e;
        if (z3 && tv8Var.u == 0) {
            z2 = true;
        }
        return uj3Var.a.b(z2);
    }

    @Override // ble
    public final void t(kie kieVar) {
        tv8 tv8Var = this.k;
        tv8Var.q = kieVar;
        tv8Var.e.k = kieVar;
    }

    @Override // ble
    public final boolean u() {
        return this.j;
    }

    @Override // ble
    public final void v(int i, long j, bx4 bx4Var, List list) {
        v2h.q(this.j);
        this.b = r06.q(list);
        this.d = true;
        this.c = bx4Var;
        tv8 tv8Var = this.k;
        tv8Var.x = -9223372036854775807L;
        tv8Var.y = false;
        x(bx4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (tv8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            tv8Var.k.b(j3, new sv8(this.e + j, i, j3));
        }
    }

    @Override // ble
    public final void w() {
        tv8 tv8Var = this.k;
        uj3 uj3Var = tv8Var.e;
        if (tv8Var.k.u() == 0) {
            uj3Var.w();
            return;
        }
        hs hsVar = new hs();
        boolean z = true;
        while (tv8Var.k.u() > 0) {
            sv8 sv8Var = (sv8) tv8Var.k.m();
            sv8Var.getClass();
            if (z) {
                int i = sv8Var.b;
                if (i == 0 || i == 1) {
                    sv8Var = new sv8(sv8Var.a, 0, sv8Var.c);
                } else {
                    uj3Var.w();
                }
                z = false;
            }
            hsVar.b(sv8Var.c, sv8Var);
        }
        tv8Var.k = hsVar;
    }

    public final void x(bx4 bx4Var) {
        ax4 a = bx4Var.a();
        kq2 kq2Var = bx4Var.L;
        if (kq2Var == null || !kq2Var.f()) {
            kq2Var = kq2.h;
        }
        a.K = kq2Var;
        bx4 bx4Var2 = new bx4(a);
        int i = !this.d ? 2 : 1;
        eje ejeVar = this.k.p;
        ejeVar.getClass();
        ejeVar.l(0, i, bx4Var2, this.b, 0L);
    }
}
