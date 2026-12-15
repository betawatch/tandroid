// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class oo7 implements jm7 {
    public final long a;
    public final long b;
    public final long c;

    public oo7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo7)) {
            return false;
        }
        oo7 oo7Var = (oo7) obj;
        return this.a == oo7Var.a && this.b == oo7Var.b && this.c == oo7Var.c;
    }

    public final int hashCode() {
        return f4f.b(this.c) + ((f4f.b(this.b) + ((f4f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}
