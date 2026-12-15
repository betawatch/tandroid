// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ok {
    public final long a;
    public final l2c b;
    public final int c;
    public final c67 d;
    public final long e;
    public final l2c f;
    public final int g;
    public final c67 h;
    public final long i;
    public final long j;

    public ok(long j, l2c l2cVar, int i, c67 c67Var, long j2, l2c l2cVar2, int i2, c67 c67Var2, long j3, long j4) {
        this.a = j;
        this.b = l2cVar;
        this.c = i;
        this.d = c67Var;
        this.e = j2;
        this.f = l2cVar2;
        this.g = i2;
        this.h = c67Var2;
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
