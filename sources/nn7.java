// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nn7 implements il7 {
    public final long a;
    public final long b;
    public final long c;

    public nn7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nn7)) {
            return false;
        }
        nn7 nn7Var = (nn7) obj;
        return this.a == nn7Var.a && this.b == nn7Var.b && this.c == nn7Var.c;
    }

    public final int hashCode() {
        return z1f.b(this.c) + ((z1f.b(this.b) + ((z1f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
