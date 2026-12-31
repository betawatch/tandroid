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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class el8 implements cpf {
    public final int a;
    public vr5 b;
    public qq4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public zof h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ hl8 k;

    public el8(hl8 hl8Var, Context context) {
        this.k = hl8Var;
        this.a = pjf.Q(context) ? 1 : 5;
        mp4 mp4Var = vr5.b;
        this.b = wd9.e;
        this.f = -9223372036854775807L;
        this.h = zof.F;
        this.i = hl8.B;
    }

    @Override // cpf
    public final Surface a() {
        a7i.q(this.j);
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        return dnfVar.k(0);
    }

    @Override // cpf
    public final void b() {
        long j = this.f;
        hl8 hl8Var = this.k;
        hl8Var.x = j;
        if (hl8Var.w >= j) {
            hl8Var.e.b();
            hl8Var.y = true;
        }
    }

    @Override // cpf
    public final void c(float f) {
        hl8 hl8Var = this.k;
        hl8Var.j.c(f);
        hl8Var.e.c(f);
    }

    @Override // cpf
    public final boolean d() {
        if (!this.j) {
            return false;
        }
        hl8 hl8Var = this.k;
        return hl8Var.u == 0 && hl8Var.y && hl8Var.e.d();
    }

    @Override // cpf
    public final void e() {
        if (this.j) {
            hl8 hl8Var = this.k;
            long j = hl8Var.w;
            hl8Var.b(false);
            dnf dnfVar = hl8Var.p;
            dnfVar.getClass();
            dnfVar.e();
            hl8Var.w = j;
        }
    }

    @Override // cpf
    public final void f(Surface surface, ypa ypaVar) {
        hl8 hl8Var = this.k;
        Pair pair = hl8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((ypa) hl8Var.t.second).equals(ypaVar)) {
            return;
        }
        hl8Var.t = Pair.create(surface, ypaVar);
        hl8Var.c(surface, ypaVar.a, ypaVar.b);
    }

    @Override // cpf
    public final boolean g(long j, apf apfVar) {
        int i;
        a7i.q(this.j);
        long j2 = j + this.e;
        hl8 hl8Var = this.k;
        vmf vmfVar = hl8Var.j;
        long j3 = vmfVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * vmfVar.c) + vmfVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = hl8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((dr6) apfVar).b();
                return true;
            }
        }
        int i2 = hl8Var.z;
        if (i2 != -1 && i2 == hl8Var.A) {
            dnf dnfVar = hl8Var.p;
            dnfVar.getClass();
            if (dnfVar.h(0) < this.a) {
                dnf dnfVar2 = hl8Var.p;
                dnfVar2.getClass();
                if (dnfVar2.g(0)) {
                    this.f = j2;
                    ((dr6) apfVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cpf
    public final void h() {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.h();
        }
    }

    @Override // cpf
    public final void i() {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.i();
        }
    }

    @Override // cpf
    public final void j(long j) {
        this.e = j;
    }

    @Override // cpf
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override // cpf
    public final void l() {
        ypa ypaVar = ypa.c;
        int i = ypaVar.a;
        int i2 = ypaVar.b;
        hl8 hl8Var = this.k;
        hl8Var.c(null, i, i2);
        hl8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // cpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(qq4 qq4Var) {
        Pair pair;
        a7i.q(!this.j);
        hl8 hl8Var = this.k;
        kf3 kf3Var = hl8Var.e;
        a7i.q(hl8Var.v == 0);
        jm2 jm2Var = qq4Var.L;
        if (jm2Var == null || !jm2Var.f()) {
            jm2Var = jm2.h;
        }
        int i = jm2Var.c;
        byte b = 2;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && wng.s()) {
                            im2 a = jm2Var.a();
                            a.c = 6;
                            jm2Var = a.a();
                            jm2 jm2Var2 = jm2Var;
                            xjb xjbVar = hl8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            zjb a2 = xjbVar.a(myLooper, null);
                            hl8Var.o = a2;
                            dnf a3 = hl8Var.b.a(hl8Var.a, jm2Var2, hl8Var, new c84(a2, (byte) 0), 0L, false);
                            hl8Var.p = a3;
                            a3.i(hl8Var.n);
                            hl8Var.p.n(hl8Var.m);
                            hl8Var.p.f();
                            pair = hl8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                ypa ypaVar = (ypa) pair.second;
                                hl8Var.c(surface, ypaVar.a, ypaVar.b);
                            }
                            kf3Var.getClass();
                            je8 je8Var = new je8(hl8Var, b);
                            zjb zjbVar = hl8Var.o;
                            Objects.requireNonNull(zjbVar);
                            c84 c84Var = new c84(zjbVar, (byte) 1);
                            kf3Var.i = je8Var;
                            kf3Var.j = c84Var;
                            hl8Var.v = (byte) 1;
                            dnf dnfVar = hl8Var.p;
                            dnfVar.getClass();
                            dnfVar.j(0);
                            hl8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (v25 e) {
                        throw new bpf(e, qq4Var);
                    }
                }
                dnf dnfVar2 = hl8Var.p;
                dnfVar2.getClass();
                dnfVar2.j(0);
                hl8Var.A++;
                this.j = true;
                return true;
            } catch (kmf e2) {
                throw new bpf(e2, qq4Var);
            }
            dnf a32 = hl8Var.b.a(hl8Var.a, jm2Var2, hl8Var, new c84(a2, (byte) 0), 0L, false);
            hl8Var.p = a32;
            a32.i(hl8Var.n);
            hl8Var.p.n(hl8Var.m);
            hl8Var.p.f();
            pair = hl8Var.t;
            if (pair != null) {
            }
            kf3Var.getClass();
            je8 je8Var2 = new je8(hl8Var, b);
            zjb zjbVar2 = hl8Var.o;
            Objects.requireNonNull(zjbVar2);
            c84 c84Var2 = new c84(zjbVar2, (byte) 1);
            kf3Var.i = je8Var2;
            kf3Var.j = c84Var2;
            hl8Var.v = (byte) 1;
        } catch (kmf e3) {
            throw new bpf(e3, qq4Var);
        }
        if (!(i == 6 ? wng.s() : i == 7 ? wng.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            log.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            jm2Var = jm2.h;
        } else if (i == 2 || i == 10) {
            jm2Var = jm2.h;
        }
        jm2 jm2Var22 = jm2Var;
        xjb xjbVar2 = hl8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        zjb a22 = xjbVar2.a(myLooper2, null);
        hl8Var.o = a22;
    }

    @Override // cpf
    public final void n(boolean z) {
        boolean z2 = this.j;
        hl8 hl8Var = this.k;
        if (z2) {
            dnf dnfVar = hl8Var.p;
            dnfVar.getClass();
            dnfVar.flush();
        }
        this.f = -9223372036854775807L;
        hl8Var.b(z);
    }

    @Override // cpf
    public final void o(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = vr5.q(list);
        qq4 qq4Var = this.c;
        if (qq4Var != null) {
            x(qq4Var);
        }
    }

    @Override // cpf
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // cpf
    public final void q(boolean z) {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.q(z);
        }
    }

    @Override // cpf
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        hl8 hl8Var = this.k;
        kf3 kf3Var = hl8Var.e;
        if (z3 && hl8Var.u == 0) {
            z2 = true;
        }
        return kf3Var.a.b(z2);
    }

    @Override // cpf
    public final void release() {
        hl8 hl8Var = this.k;
        if (hl8Var.v == 2) {
            return;
        }
        zjb zjbVar = hl8Var.o;
        if (zjbVar != null) {
            zjbVar.h();
        }
        dnf dnfVar = hl8Var.p;
        if (dnfVar != null) {
            dnfVar.release();
        }
        hl8Var.t = null;
        hl8Var.v = (byte) 2;
    }

    @Override // cpf
    public final void s(jmf jmfVar) {
        hl8 hl8Var = this.k;
        hl8Var.q = jmfVar;
        hl8Var.e.k = jmfVar;
    }

    @Override // cpf
    public final boolean t() {
        return this.j;
    }

    @Override // cpf
    public final void u(int i, long j, qq4 qq4Var, List list) {
        a7i.q(this.j);
        this.b = vr5.q(list);
        this.d = true;
        this.c = qq4Var;
        hl8 hl8Var = this.k;
        hl8Var.x = -9223372036854775807L;
        hl8Var.y = false;
        x(qq4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (hl8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            hl8Var.k.b(j3, new gl8(this.e + j, i, j3));
        }
    }

    @Override // cpf
    public final void v() {
        hl8 hl8Var = this.k;
        kf3 kf3Var = hl8Var.e;
        if (hl8Var.k.u() == 0) {
            kf3Var.v();
            return;
        }
        wr wrVar = new wr();
        boolean z = true;
        while (hl8Var.k.u() > 0) {
            gl8 gl8Var = (gl8) hl8Var.k.m();
            gl8Var.getClass();
            if (z) {
                int i = gl8Var.b;
                if (i == 0 || i == 1) {
                    gl8Var = new gl8(gl8Var.a, 0, gl8Var.c);
                } else {
                    kf3Var.v();
                }
                z = false;
            }
            wrVar.b(gl8Var.c, gl8Var);
        }
        hl8Var.k = wrVar;
    }

    @Override // cpf
    public final void w(ej4 ej4Var) {
        this.h = ej4Var;
        this.i = mq3.a;
    }

    public final void x(qq4 qq4Var) {
        pq4 a = qq4Var.a();
        jm2 jm2Var = qq4Var.L;
        if (jm2Var == null || !jm2Var.f()) {
            jm2Var = jm2.h;
        }
        a.K = jm2Var;
        qq4 qq4Var2 = new qq4(a);
        int i = !this.d ? 2 : 1;
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        dnfVar.m(0, i, qq4Var2, this.b, 0L);
    }
}
