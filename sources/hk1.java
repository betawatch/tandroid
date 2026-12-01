// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hk1 implements fk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final a26 d;

    public hk1(long j, long j2, boolean z, a26 a26Var) {
        x1f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = a26Var;
    }

    @Override // ej7
    public final kq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hk1.class != obj.getClass()) {
            return false;
        }
        hk1 hk1Var = (hk1) obj;
        return this.a == hk1Var.a && this.b == hk1Var.b && this.c == hk1Var.c && Objects.equals(this.d, hk1Var.d);
    }

    public final int hashCode() {
        int b = (((sye.b(this.b) + ((sye.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        a26 a26Var = this.d;
        return b + (a26Var != null ? a26Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : sw6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        a26 a26Var = this.d;
        if (a26Var != null) {
            str = ", title=" + a26Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}
