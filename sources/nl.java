// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nl {
    public final long a;
    public final nud b;
    public final int c;
    public final jc7 d;
    public final long e;
    public final nud f;
    public final int g;
    public final jc7 h;
    public final long i;
    public final long j;

    public nl(long j, nud nudVar, int i, jc7 jc7Var, long j2, nud nudVar2, int i2, jc7 jc7Var2, long j3, long j4) {
        this.a = j;
        this.b = nudVar;
        this.c = i;
        this.d = jc7Var;
        this.e = j2;
        this.f = nudVar2;
        this.g = i2;
        this.h = jc7Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nl.class != obj.getClass()) {
            return false;
        }
        nl nlVar = (nl) obj;
        return this.a == nlVar.a && this.c == nlVar.c && this.e == nlVar.e && this.g == nlVar.g && this.i == nlVar.i && this.j == nlVar.j && this.b.equals(nlVar.b) && Objects.equals(this.d, nlVar.d) && Objects.equals(this.f, nlVar.f) && Objects.equals(this.h, nlVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
