// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tk1 implements rk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final u06 d;

    public tk1(long j, long j2, boolean z, u06 u06Var) {
        kze.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = u06Var;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tk1.class != obj.getClass()) {
            return false;
        }
        tk1 tk1Var = (tk1) obj;
        return this.a == tk1Var.a && this.b == tk1Var.b && this.c == tk1Var.c && Objects.equals(this.d, tk1Var.d);
    }

    public final int hashCode() {
        int b = (((dwe.b(this.b) + ((dwe.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        u06 u06Var = this.d;
        return b + (u06Var != null ? u06Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : ow6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        u06 u06Var = this.d;
        if (u06Var != null) {
            str = ", title=" + u06Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
