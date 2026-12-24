// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cl1 implements al1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final z56 d;

    public cl1(long j, long j2, boolean z, z56 z56Var) {
        uaf.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = z56Var;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cl1.class != obj.getClass()) {
            return false;
        }
        cl1 cl1Var = (cl1) obj;
        return this.a == cl1Var.a && this.b == cl1Var.b && this.c == cl1Var.c && Objects.equals(this.d, cl1Var.d);
    }

    public final int hashCode() {
        int b = (((l7f.b(this.b) + ((l7f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        z56 z56Var = this.d;
        return b + (z56Var != null ? z56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : j47.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        z56 z56Var = this.d;
        if (z56Var != null) {
            str = ", title=" + z56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
