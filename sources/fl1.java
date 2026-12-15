// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final n56 d;

    public fl1(long j, long j2, boolean z, n56 n56Var) {
        o7f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = n56Var;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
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
        int b = (((h4f.b(this.b) + ((h4f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        n56 n56Var = this.d;
        return b + (n56Var != null ? n56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : g37.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        n56 n56Var = this.d;
        if (n56Var != null) {
            str = ", title=" + n56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
