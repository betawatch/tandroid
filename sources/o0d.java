// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o0d implements uh5 {
    public final o1d a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public o0d(o1d o1dVar, int i, long j) {
        this.a = o1dVar;
        this.b = i;
        this.c = j;
    }

    @Override // uaa
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override // uaa
    public final bf3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // p88
    public final void c(q14 q14Var, long j, ix4 ix4Var, boolean z) {
        int i;
        String scheme;
        n67 n67Var = q14Var.a.b;
        boolean equals = (n67Var == null || (scheme = n67Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = q14Var.b(j);
        AtomicLong atomicLong = this.d;
        if (ix4Var != null) {
            if (ix4Var.G % j38.J2 != 0) {
                hx4 a = ix4Var.a();
                a.z = ix4Var.B;
                a.A = ix4Var.A;
                a.F = 0;
                ix4Var = new ix4(a);
            }
            ix4 ix4Var2 = ix4Var;
            if (equals) {
                i = 4;
            } else {
                String str = ix4Var2.t;
                str.getClass();
                if (zt7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!zt7.m(str)) {
                        wo6.j("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.l(this.b, i, ix4Var2, q14Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // uaa
    public final int d() {
        return this.a.g(this.b);
    }

    @Override // uaa
    public final int e(Bitmap bitmap, jy2 jy2Var) {
        return this.a.n(this.b, bitmap, jy2Var) ? 1 : 2;
    }

    @Override // uaa
    public final void f() {
        this.a.q(this.b);
    }

    @Override // uaa
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // uaa
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
