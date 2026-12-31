// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ba3 implements s25 {
    public final Context a;
    public final aa3 b;
    public wd3 c;
    public final jm2 d;
    public q25 e;
    public r25 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public p25 g = new wn2((byte) 20);
    public Executor h = mq3.a;

    public ba3(Context context, aa3 aa3Var, jm2 jm2Var) {
        this.a = context;
        this.b = aa3Var;
        this.d = jm2Var;
        byte b = 17;
        this.e = new wii(b);
        this.f = new jri(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = wng.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            knh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            nr8 h = nr8.h(this.j, this.k);
            int b = qr5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            wd9 o = vr5.o(1, objArr);
            wd9 wd9Var = wd9.e;
            jm2 jm2Var = this.d;
            this.c = wd3.j(this.a, o, wd9Var, jm2Var, jm2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // s25
    public final void b() {
        this.f.k();
    }

    @Override // s25
    public final void c(m25 m25Var, t25 t25Var, long j) {
        try {
            a(t25Var.c, t25Var.d);
            this.c.getClass();
            throw null;
        } catch (kmf | v25 e) {
            this.h.execute(new bf2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // s25
    public final void d(t25 t25Var) {
        this.e.E(t25Var);
        this.e.C();
    }

    @Override // s25
    public final void e(Executor executor, ye3 ye3Var) {
        this.g = ye3Var;
        this.h = executor;
    }

    @Override // s25
    public final void f(f17 f17Var) {
        this.f = f17Var;
    }

    @Override // s25
    public final void flush() {
        wd3 wd3Var = this.c;
        if (wd3Var != null) {
            wd3Var.flush();
        }
        this.e.t0();
        this.e.C();
    }

    @Override // s25
    public final void g(q25 q25Var) {
        this.e = q25Var;
        q25Var.C();
    }

    @Override // s25
    public final void release() {
        wd3 wd3Var = this.c;
        if (wd3Var != null) {
            wd3Var.release();
        }
        try {
            wng.d();
        } catch (v25 e) {
            throw new kmf(e);
        }
    }
}
