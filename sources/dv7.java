// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dv7 implements ws7 {
    public final long a;
    public final long b;
    public final long c;

    public dv7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv7)) {
            return false;
        }
        dv7 dv7Var = (dv7) obj;
        return this.a == dv7Var.a && this.b == dv7Var.b && this.c == dv7Var.c;
    }

    public final int hashCode() {
        return czg.b(this.c) + ((czg.b(this.b) + ((czg.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public dv7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
