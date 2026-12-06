// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class um7 implements pk7 {
    public final long a;
    public final long b;
    public final long c;

    public um7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um7)) {
            return false;
        }
        um7 um7Var = (um7) obj;
        return this.a == um7Var.a && this.b == um7Var.b && this.c == um7Var.c;
    }

    public final int hashCode() {
        return l1f.b(this.c) + ((l1f.b(this.b) + ((l1f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
