// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class czc implements qh5 {
    public final c0d a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public czc(c0d c0dVar, int i, long j) {
        this.a = c0dVar;
        this.b = i;
        this.c = j;
    }

    @Override // u9a
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override // u9a
    public final ze3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // s78
    public final void c(o14 o14Var, long j, gx4 gx4Var, boolean z) {
        int i;
        String scheme;
        y57 y57Var = o14Var.a.b;
        boolean equals = (y57Var == null || (scheme = y57Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = o14Var.b(j);
        AtomicLong atomicLong = this.d;
        if (gx4Var != null) {
            if (gx4Var.G % v28.J2 != 0) {
                fx4 a = gx4Var.a();
                a.z = gx4Var.B;
                a.A = gx4Var.A;
                a.F = 0;
                gx4Var = new gx4(a);
            }
            gx4 gx4Var2 = gx4Var;
            if (equals) {
                i = 4;
            } else {
                String str = gx4Var2.t;
                str.getClass();
                if (lt7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!lt7.m(str)) {
                        to6.k("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.l(this.b, i, gx4Var2, o14Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // u9a
    public final int d() {
        return this.a.g(this.b);
    }

    @Override // u9a
    public final int e(Bitmap bitmap, hy2 hy2Var) {
        return this.a.n(this.b, bitmap, hy2Var) ? 1 : 2;
    }

    @Override // u9a
    public final void f() {
        this.a.q(this.b);
    }

    @Override // u9a
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
