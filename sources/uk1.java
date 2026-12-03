// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uk1 implements sk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final t26 d;

    public uk1(long j, long j2, boolean z, t26 t26Var) {
        v2f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = t26Var;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uk1.class != obj.getClass()) {
            return false;
        }
        uk1 uk1Var = (uk1) obj;
        return this.a == uk1Var.a && this.b == uk1Var.b && this.c == uk1Var.c && Objects.equals(this.d, uk1Var.d);
    }

    public final int hashCode() {
        int b = (((qze.b(this.b) + ((qze.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        t26 t26Var = this.d;
        return b + (t26Var != null ? t26Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : my6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        t26 t26Var = this.d;
        if (t26Var != null) {
            str = ", title=" + t26Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}
