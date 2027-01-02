// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cl {
    public final long a;
    public final dze b;
    public final int c;
    public final c17 d;
    public final long e;
    public final dze f;
    public final int g;
    public final c17 h;
    public final long i;
    public final long j;

    public cl(long j, dze dzeVar, int i, c17 c17Var, long j2, dze dzeVar2, int i2, c17 c17Var2, long j3, long j4) {
        this.a = j;
        this.b = dzeVar;
        this.c = i;
        this.d = c17Var;
        this.e = j2;
        this.f = dzeVar2;
        this.g = i2;
        this.h = c17Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cl.class != obj.getClass()) {
            return false;
        }
        cl clVar = (cl) obj;
        return this.a == clVar.a && this.c == clVar.c && this.e == clVar.e && this.g == clVar.g && this.i == clVar.i && this.j == clVar.j && this.b.equals(clVar.b) && Objects.equals(this.d, clVar.d) && Objects.equals(this.f, clVar.f) && Objects.equals(this.h, clVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
