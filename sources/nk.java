// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nk {
    public final long a;
    public final j0c b;
    public final int c;
    public final b57 d;
    public final long e;
    public final j0c f;
    public final int g;
    public final b57 h;
    public final long i;
    public final long j;

    public nk(long j, j0c j0cVar, int i, b57 b57Var, long j2, j0c j0cVar2, int i2, b57 b57Var2, long j3, long j4) {
        this.a = j;
        this.b = j0cVar;
        this.c = i;
        this.d = b57Var;
        this.e = j2;
        this.f = j0cVar2;
        this.g = i2;
        this.h = b57Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nk.class != obj.getClass()) {
            return false;
        }
        nk nkVar = (nk) obj;
        return this.a == nkVar.a && this.c == nkVar.c && this.e == nkVar.e && this.g == nkVar.g && this.i == nkVar.i && this.j == nkVar.j && this.b.equals(nkVar.b) && Objects.equals(this.d, nkVar.d) && Objects.equals(this.f, nkVar.f) && Objects.equals(this.h, nkVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
