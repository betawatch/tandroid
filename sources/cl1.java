// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cl1 implements al1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final m46 d;

    public cl1(long j, long j2, boolean z, m46 m46Var) {
        g5f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = m46Var;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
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
        int b = (((z1f.b(this.b) + ((z1f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        m46 m46Var = this.d;
        return b + (m46Var != null ? m46Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : xz6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        m46 m46Var = this.d;
        if (m46Var != null) {
            str = ", title=" + m46Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
