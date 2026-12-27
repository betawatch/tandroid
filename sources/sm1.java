// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sm1 implements qm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final qb6 d;

    public sm1(long j, long j2, boolean z, qb6 qb6Var) {
        v2h.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = qb6Var;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sm1.class != obj.getClass()) {
            return false;
        }
        sm1 sm1Var = (sm1) obj;
        return this.a == sm1Var.a && this.b == sm1Var.b && this.c == sm1Var.c && Objects.equals(this.d, sm1Var.d);
    }

    public final int hashCode() {
        int b = (((czg.b(this.b) + ((czg.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        qb6 qb6Var = this.d;
        return b + (qb6Var != null ? qb6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : cz6.m(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        qb6 qb6Var = this.d;
        if (qb6Var != null) {
            str = ", title=" + qb6Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
