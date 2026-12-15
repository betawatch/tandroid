// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ok {
    public final long a;
    public final h2c b;
    public final int c;
    public final z57 d;
    public final long e;
    public final h2c f;
    public final int g;
    public final z57 h;
    public final long i;
    public final long j;

    public ok(long j, h2c h2cVar, int i, z57 z57Var, long j2, h2c h2cVar2, int i2, z57 z57Var2, long j3, long j4) {
        this.a = j;
        this.b = h2cVar;
        this.c = i;
        this.d = z57Var;
        this.e = j2;
        this.f = h2cVar2;
        this.g = i2;
        this.h = z57Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ok.class != obj.getClass()) {
            return false;
        }
        ok okVar = (ok) obj;
        return this.a == okVar.a && this.c == okVar.c && this.e == okVar.e && this.g == okVar.g && this.i == okVar.i && this.j == okVar.j && this.b.equals(okVar.b) && Objects.equals(this.d, okVar.d) && Objects.equals(this.f, okVar.f) && Objects.equals(this.h, okVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
