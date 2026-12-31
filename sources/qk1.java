// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qk1 implements ok1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final k26 d;

    public qk1(long j, long j2, boolean z, k26 k26Var) {
        a7i.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = k26Var;
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qk1.class != obj.getClass()) {
            return false;
        }
        qk1 qk1Var = (qk1) obj;
        return this.a == qk1Var.a && this.b == qk1Var.b && this.c == qk1Var.c && Objects.equals(this.d, qk1Var.d);
    }

    public final int hashCode() {
        int h = (((of4.h(this.b) + ((of4.h(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        k26 k26Var = this.d;
        return h + (k26Var != null ? k26Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : zo6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        k26 k26Var = this.d;
        if (k26Var != null) {
            str = ", title=" + k26Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
