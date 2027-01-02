// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cmf implements t85 {
    public final dnf a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public cmf(dnf dnfVar, int i, long j) {
        this.a = dnfVar;
        this.b = i;
        this.c = j;
    }

    @Override // ks9
    public final Surface a() {
        return this.a.k(this.b);
    }

    @Override // ks9
    public final d93 b() {
        throw new UnsupportedOperationException();
    }

    @Override // nv7
    public final void c(iv3 iv3Var, long j, wo4 wo4Var, boolean z) {
        int i;
        String scheme;
        ku6 ku6Var = iv3Var.a.b;
        boolean equals = (ku6Var == null || (scheme = ku6Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long b = iv3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (wo4Var != null) {
            if (wo4Var.G % jq7.J2 != 0) {
                vo4 a = wo4Var.a();
                a.z = wo4Var.B;
                a.A = wo4Var.A;
                a.F = 0;
                wo4Var = new wo4(a);
            }
            wo4 wo4Var2 = wo4Var;
            if (equals) {
                i = 4;
            } else {
                String str = wo4Var2.t;
                str.getClass();
                if (ch7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!ch7.m(str)) {
                        ld6.l("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.m(this.b, i, wo4Var2, iv3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override // ks9
    public final int d() {
        return this.a.h(this.b);
    }

    @Override // ks9
    public final int e(Bitmap bitmap, ys2 ys2Var) {
        return this.a.o(this.b, bitmap, ys2Var) ? 1 : 2;
    }

    @Override // ks9
    public final void f() {
        this.a.r(this.b);
    }

    @Override // ks9
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final boolean h(long j) {
        return this.a.g(this.b);
    }
}
