// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class al {
    public final long a;
    public final dqe b;
    public final int c;
    public final h77 d;
    public final long e;
    public final dqe f;
    public final int g;
    public final h77 h;
    public final long i;
    public final long j;

    public al(long j, dqe dqeVar, int i, h77 h77Var, long j2, dqe dqeVar2, int i2, h77 h77Var2, long j3, long j4) {
        this.a = j;
        this.b = dqeVar;
        this.c = i;
        this.d = h77Var;
        this.e = j2;
        this.f = dqeVar2;
        this.g = i2;
        this.h = h77Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || al.class != obj.getClass()) {
            return false;
        }
        al alVar = (al) obj;
        return this.a == alVar.a && this.c == alVar.c && this.e == alVar.e && this.g == alVar.g && this.i == alVar.i && this.j == alVar.j && this.b.equals(alVar.b) && Objects.equals(this.d, alVar.d) && Objects.equals(this.f, alVar.f) && Objects.equals(this.h, alVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
