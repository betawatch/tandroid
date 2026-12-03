// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dm7 implements yj7 {
    public final long a;
    public final long b;
    public final long c;

    public dm7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // yj7
    public final er4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm7)) {
            return false;
        }
        dm7 dm7Var = (dm7) obj;
        return this.a == dm7Var.a && this.b == dm7Var.b && this.c == dm7Var.c;
    }

    public final int hashCode() {
        return qze.b(this.c) + ((qze.b(this.b) + ((qze.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}
