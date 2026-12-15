// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final k56 d;

    public fl1(long j, long j2, boolean z, k56 k56Var) {
        k7f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = k56Var;
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fl1.class != obj.getClass()) {
            return false;
        }
        fl1 fl1Var = (fl1) obj;
        return this.a == fl1Var.a && this.b == fl1Var.b && this.c == fl1Var.c && Objects.equals(this.d, fl1Var.d);
    }

    public final int hashCode() {
        int b = (((d4f.b(this.b) + ((d4f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        k56 k56Var = this.d;
        return b + (k56Var != null ? k56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : d37.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        k56 k56Var = this.d;
        if (k56Var != null) {
            str = ", title=" + k56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}
