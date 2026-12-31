// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cl {
    public final long a;
    public final zye b;
    public final int c;
    public final k37 d;
    public final long e;
    public final zye f;
    public final int g;
    public final k37 h;
    public final long i;
    public final long j;

    public cl(long j, zye zyeVar, int i, k37 k37Var, long j2, zye zyeVar2, int i2, k37 k37Var2, long j3, long j4) {
        this.a = j;
        this.b = zyeVar;
        this.c = i;
        this.d = k37Var;
        this.e = j2;
        this.f = zyeVar2;
        this.g = i2;
        this.h = k37Var2;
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
