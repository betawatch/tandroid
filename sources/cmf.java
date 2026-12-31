// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cmf implements pa5 {
    public final dnf a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public cmf(dnf dnfVar, int i, long j) {
        this.a = dnfVar;
        this.b = i;
        this.c = j;
    }

    @Override // sw9
    public final Surface a() {
        return this.a.k(this.b);
    }

    @Override // sw9
    public final ia3 b() {
        throw new UnsupportedOperationException();
    }

    @Override // dy7
    public final void c(tw3 tw3Var, long j, qq4 qq4Var, boolean z) {
        int i;
        String scheme;
        sw6 sw6Var = tw3Var.a.b;
        boolean equals = (sw6Var == null || (scheme = sw6Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = tw3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (qq4Var != null) {
            if (qq4Var.G % ws7.J2 != 0) {
                pq4 a = qq4Var.a();
                a.z = qq4Var.B;
                a.A = qq4Var.A;
                a.F = 0;
                qq4Var = new qq4(a);
            }
            qq4 qq4Var2 = qq4Var;
            if (equals) {
                i = 4;
            } else {
                String str = qq4Var2.t;
                str.getClass();
                if (rj7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!rj7.m(str)) {
                        qf6.j("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.m(this.b, i, qq4Var2, tw3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // sw9
    public final int d() {
        return this.a.h(this.b);
    }

    @Override // sw9
    public final int e(Bitmap bitmap, vt2 vt2Var) {
        return this.a.o(this.b, bitmap, vt2Var) ? 1 : 2;
    }

    @Override // sw9
    public final void f() {
        this.a.r(this.b);
    }

    @Override // sw9
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // sw9
    public final boolean h(long j) {
        return this.a.g(this.b);
    }
}
