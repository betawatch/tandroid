// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final l56 d;

    public fl1(long j, long j2, boolean z, l56 l56Var) {
        m7f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = l56Var;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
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
        int b = (((f4f.b(this.b) + ((f4f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        l56 l56Var = this.d;
        return b + (l56Var != null ? l56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : e37.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        l56 l56Var = this.d;
        if (l56Var != null) {
            str = ", title=" + l56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}
