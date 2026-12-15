// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final i56 d;

    public fl1(long j, long j2, boolean z, i56 i56Var) {
        a7f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = i56Var;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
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
        int b = (((t3f.b(this.b) + ((t3f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        i56 i56Var = this.d;
        return b + (i56Var != null ? i56Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : a37.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        i56 i56Var = this.d;
        if (i56Var != null) {
            str = ", title=" + i56Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
