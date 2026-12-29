// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jl1 implements hl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final v56 d;

    public jl1(long j, long j2, boolean z, v56 v56Var) {
        wyh.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = v56Var;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jl1.class != obj.getClass()) {
            return false;
        }
        jl1 jl1Var = (jl1) obj;
        return this.a == jl1Var.a && this.b == jl1Var.b && this.c == jl1Var.c && Objects.equals(this.d, jl1Var.d);
    }

    public final int hashCode() {
        int b = (((yuh.b(this.b) + ((yuh.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        v56 v56Var = this.d;
        return b + (v56Var != null ? v56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : zt6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        v56 v56Var = this.d;
        if (v56Var != null) {
            str = ", title=" + v56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
