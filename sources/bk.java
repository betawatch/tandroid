// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bk {
    public final long a;
    public final wxb b;
    public final int c;
    public final r37 d;
    public final long e;
    public final wxb f;
    public final int g;
    public final r37 h;
    public final long i;
    public final long j;

    public bk(long j, wxb wxbVar, int i, r37 r37Var, long j2, wxb wxbVar2, int i2, r37 r37Var2, long j3, long j4) {
        this.a = j;
        this.b = wxbVar;
        this.c = i;
        this.d = r37Var;
        this.e = j2;
        this.f = wxbVar2;
        this.g = i2;
        this.h = r37Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bk.class != obj.getClass()) {
            return false;
        }
        bk bkVar = (bk) obj;
        return this.a == bkVar.a && this.c == bkVar.c && this.e == bkVar.e && this.g == bkVar.g && this.i == bkVar.i && this.j == bkVar.j && this.b.equals(bkVar.b) && Objects.equals(this.d, bkVar.d) && Objects.equals(this.f, bkVar.f) && Objects.equals(this.h, bkVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
