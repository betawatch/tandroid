// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eie implements jh5 {
    public final eje a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public eie(eje ejeVar, int i, long j) {
        this.a = ejeVar;
        this.b = i;
        this.c = j;
    }

    @Override // n9a
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override // n9a
    public final se3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // n78
    public final void c(k14 k14Var, long j, bx4 bx4Var, boolean z) {
        int i;
        String scheme;
        s57 s57Var = k14Var.a.b;
        boolean equals = (s57Var == null || (scheme = s57Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = k14Var.b(j);
        AtomicLong atomicLong = this.d;
        if (bx4Var != null) {
            if (bx4Var.G % q28.J2 != 0) {
                ax4 a = bx4Var.a();
                a.z = bx4Var.B;
                a.A = bx4Var.A;
                a.F = 0;
                bx4Var = new bx4(a);
            }
            bx4 bx4Var2 = bx4Var;
            if (equals) {
                i = 4;
            } else {
                String str = bx4Var2.t;
                str.getClass();
                if (ht7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!ht7.m(str)) {
                        no6.j("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.l(this.b, i, bx4Var2, k14Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // n9a
    public final int d() {
        return this.a.g(this.b);
    }

    @Override // n9a
    public final int e(Bitmap bitmap, ay2 ay2Var) {
        return this.a.n(this.b, bitmap, ay2Var) ? 1 : 2;
    }

    @Override // n9a
    public final void f() {
        this.a.q(this.b);
    }

    @Override // n9a
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
