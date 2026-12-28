// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class il1 implements gl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final u56 d;

    public il1(long j, long j2, boolean z, u56 u56Var) {
        evh.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = u56Var;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || il1.class != obj.getClass()) {
            return false;
        }
        il1 il1Var = (il1) obj;
        return this.a == il1Var.a && this.b == il1Var.b && this.c == il1Var.c && Objects.equals(this.d, il1Var.d);
    }

    public final int hashCode() {
        int b = (((frh.b(this.b) + ((frh.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        u56 u56Var = this.d;
        return b + (u56Var != null ? u56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : ss6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        u56 u56Var = this.d;
        if (u56Var != null) {
            str = ", title=" + u56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // hm7
    public final void b(tz6 tz6Var) {
    }
}
