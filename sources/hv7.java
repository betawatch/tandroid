// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hv7 implements at7 {
    public final long a;
    public final long b;
    public final long c;

    public hv7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv7)) {
            return false;
        }
        hv7 hv7Var = (hv7) obj;
        return this.a == hv7Var.a && this.b == hv7Var.b && this.c == hv7Var.c;
    }

    public final int hashCode() {
        return bgf.b(this.c) + ((bgf.b(this.b) + ((bgf.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public hv7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
