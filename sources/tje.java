// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tje implements lh5 {
    public final tke a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public tje(tke tkeVar, int i, long j) {
        this.a = tkeVar;
        this.b = i;
        this.c = j;
    }

    @Override // maa
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override // maa
    public final te3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // k88
    public final void c(l14 l14Var, long j, cx4 cx4Var, boolean z) {
        int i;
        String scheme;
        g67 g67Var = l14Var.a.b;
        boolean equals = (g67Var == null || (scheme = g67Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = l14Var.b(j);
        AtomicLong atomicLong = this.d;
        if (cx4Var != null) {
            if (cx4Var.G % e38.J2 != 0) {
                bx4 a = cx4Var.a();
                a.z = cx4Var.B;
                a.A = cx4Var.A;
                a.F = 0;
                cx4Var = new cx4(a);
            }
            cx4 cx4Var2 = cx4Var;
            if (equals) {
                i = 4;
            } else {
                String str = cx4Var2.t;
                str.getClass();
                if (vt7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!vt7.m(str)) {
                        po6.j("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.l(this.b, i, cx4Var2, l14Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // maa
    public final int d() {
        return this.a.g(this.b);
    }

    @Override // maa
    public final int e(Bitmap bitmap, by2 by2Var) {
        return this.a.n(this.b, bitmap, by2Var) ? 1 : 2;
    }

    @Override // maa
    public final void f() {
        this.a.q(this.b);
    }

    @Override // maa
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // maa
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
