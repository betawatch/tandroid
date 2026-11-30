// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kj7 implements ah7 {
    public final long a;
    public final long b;
    public final long c;

    public kj7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj7)) {
            return false;
        }
        kj7 kj7Var = (kj7) obj;
        return this.a == kj7Var.a && this.b == kj7Var.b && this.c == kj7Var.c;
    }

    public final int hashCode() {
        return qve.b(this.c) + ((qve.b(this.b) + ((qve.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}
