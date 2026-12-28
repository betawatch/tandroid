// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eaf implements hd5 {
    public final ebf a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public eaf(ebf ebfVar, int i, long j) {
        this.a = ebfVar;
        this.b = i;
        this.c = j;
    }

    @Override // x0a
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override // x0a
    public final wb3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // u08
    public final void c(jy3 jy3Var, long j, dt4 dt4Var, boolean z) {
        int i;
        String scheme;
        iz6 iz6Var = jy3Var.a.b;
        boolean equals = (iz6Var == null || (scheme = iz6Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = jy3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (dt4Var != null) {
            if (dt4Var.G % yv7.J2 != 0) {
                ct4 a = dt4Var.a();
                a.z = dt4Var.B;
                a.A = dt4Var.A;
                a.F = 0;
                dt4Var = new dt4(a);
            }
            dt4 dt4Var2 = dt4Var;
            if (equals) {
                i = 4;
            } else {
                String str = dt4Var2.t;
                str.getClass();
                if (sm7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!sm7.m(str)) {
                        ji6.l("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.l(this.b, i, dt4Var2, jy3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // x0a
    public final int d() {
        return this.a.g(this.b);
    }

    @Override // x0a
    public final int e(Bitmap bitmap, jv2 jv2Var) {
        return this.a.n(this.b, bitmap, jv2Var) ? 1 : 2;
    }

    @Override // x0a
    public final void f() {
        this.a.q(this.b);
    }

    @Override // x0a
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
