// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class al1 implements yk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final j36 d;

    public al1(long j, long j2, boolean z, j36 j36Var) {
        u4f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = j36Var;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || al1.class != obj.getClass()) {
            return false;
        }
        al1 al1Var = (al1) obj;
        return this.a == al1Var.a && this.b == al1Var.b && this.c == al1Var.c && Objects.equals(this.d, al1Var.d);
    }

    public final int hashCode() {
        int b = (((l1f.b(this.b) + ((l1f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        j36 j36Var = this.d;
        return b + (j36Var != null ? j36Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : ez6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        j36 j36Var = this.d;
        if (j36Var != null) {
            str = ", title=" + j36Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
