// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jk1 implements hk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final h06 d;

    public jk1(long j, long j2, boolean z, h06 h06Var) {
        d7i.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = h06Var;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jk1.class != obj.getClass()) {
            return false;
        }
        jk1 jk1Var = (jk1) obj;
        return this.a == jk1Var.a && this.b == jk1Var.b && this.c == jk1Var.c && Objects.equals(this.d, jk1Var.d);
    }

    public final int hashCode() {
        int h = (((vd4.h(this.b) + ((vd4.h(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        h06 h06Var = this.d;
        return h + (h06Var != null ? h06Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : tm6.o(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        h06 h06Var = this.d;
        if (h06Var != null) {
            str = ", title=" + h06Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
