// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nl7 implements gj7 {
    public final long a;
    public final long b;
    public final long c;

    public nl7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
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
        if (!(obj instanceof nl7)) {
            return false;
        }
        nl7 nl7Var = (nl7) obj;
        return this.a == nl7Var.a && this.b == nl7Var.b && this.c == nl7Var.c;
    }

    public final int hashCode() {
        return of4.h(this.c) + ((of4.h(this.b) + ((of4.h(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public nl7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
