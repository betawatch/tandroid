// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hk1 implements fk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final z16 d;

    public hk1(long j, long j2, boolean z, z16 z16Var) {
        y1f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = z16Var;
    }

    @Override // ej7
    public final jq4 a() {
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
        int b = (((tye.b(this.b) + ((tye.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        z16 z16Var = this.d;
        return b + (z16Var != null ? z16Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : rw6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        z16 z16Var = this.d;
        if (z16Var != null) {
            str = ", title=" + z16Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}
