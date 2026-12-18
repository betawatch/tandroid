// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bm1 implements zl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final sa6 d;

    public bm1(long j, long j2, boolean z, sa6 sa6Var) {
        nif.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sa6Var;
    }

    @Override // cs7
    public final ew4 a() {
        return null;
    }

    @Override // cs7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bm1.class != obj.getClass()) {
            return false;
        }
        bm1 bm1Var = (bm1) obj;
        return this.a == bm1Var.a && this.b == bm1Var.b && this.c == bm1Var.c && Objects.equals(this.d, bm1Var.d);
    }

    public final int hashCode() {
        int b = (((tef.b(this.b) + ((tef.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        sa6 sa6Var = this.d;
        return b + (sa6Var != null ? sa6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : ny6.l(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        sa6 sa6Var = this.d;
        if (sa6Var != null) {
            str = ", title=" + sa6Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // cs7
    public final void b(m57 m57Var) {
    }
}
