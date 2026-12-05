// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uk1 implements sk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final e36 d;

    public uk1(long j, long j2, boolean z, e36 e36Var) {
        q4f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = e36Var;
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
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
        int b = (((h1f.b(this.b) + ((h1f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        e36 e36Var = this.d;
        return b + (e36Var != null ? e36Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : wx6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        e36 e36Var = this.d;
        if (e36Var != null) {
            str = ", title=" + e36Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
