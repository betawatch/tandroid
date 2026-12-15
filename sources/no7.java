// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class no7 implements im7 {
    public final long a;
    public final long b;
    public final long c;

    public no7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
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
        if (!(obj instanceof no7)) {
            return false;
        }
        no7 no7Var = (no7) obj;
        return this.a == no7Var.a && this.b == no7Var.b && this.c == no7Var.c;
    }

    public final int hashCode() {
        return d4f.b(this.c) + ((d4f.b(this.b) + ((d4f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}
