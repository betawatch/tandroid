// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final p46 d;

    public fl1(long j, long j2, boolean z, p46 p46Var) {
        p5f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = p46Var;
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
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
        int b = (((i2f.b(this.b) + ((i2f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        p46 p46Var = this.d;
        return b + (p46Var != null ? p46Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : j07.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        p46 p46Var = this.d;
        if (p46Var != null) {
            str = ", title=" + p46Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}
