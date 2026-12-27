// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nl {
    public final long a;
    public final awd b;
    public final int c;
    public final xc7 d;
    public final long e;
    public final awd f;
    public final int g;
    public final xc7 h;
    public final long i;
    public final long j;

    public nl(long j, awd awdVar, int i, xc7 xc7Var, long j2, awd awdVar2, int i2, xc7 xc7Var2, long j3, long j4) {
        this.a = j;
        this.b = awdVar;
        this.c = i;
        this.d = xc7Var;
        this.e = j2;
        this.f = awdVar2;
        this.g = i2;
        this.h = xc7Var2;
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
