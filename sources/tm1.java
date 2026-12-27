// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tm1 implements rm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final sb6 d;

    public tm1(long j, long j2, boolean z, sb6 sb6Var) {
        i4h.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sb6Var;
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tm1.class != obj.getClass()) {
            return false;
        }
        tm1 tm1Var = (tm1) obj;
        return this.a == tm1Var.a && this.b == tm1Var.b && this.c == tm1Var.c && Objects.equals(this.d, tm1Var.d);
    }

    public final int hashCode() {
        int b = (((q0h.b(this.b) + ((q0h.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        sb6 sb6Var = this.d;
        return b + (sb6Var != null ? sb6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : qz6.m(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        sb6 sb6Var = this.d;
        if (sb6Var != null) {
            str = ", title=" + sb6Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
