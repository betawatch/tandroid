// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uk1 implements sk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final u26 d;

    public uk1(long j, long j2, boolean z, u26 u26Var) {
        w2f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = u26Var;
    }

    @Override // yj7
    public final dr4 a() {
        return null;
    }

    @Override // yj7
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
        int b = (((rze.b(this.b) + ((rze.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        u26 u26Var = this.d;
        return b + (u26Var != null ? u26Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : ny6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        u26 u26Var = this.d;
        if (u26Var != null) {
            str = ", title=" + u26Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // yj7
    public final void b(ix6 ix6Var) {
    }
}
