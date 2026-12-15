// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ko7 implements fm7 {
    public final long a;
    public final long b;
    public final long c;

    public ko7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko7)) {
            return false;
        }
        ko7 ko7Var = (ko7) obj;
        return this.a == ko7Var.a && this.b == ko7Var.b && this.c == ko7Var.c;
    }

    public final int hashCode() {
        return t3f.b(this.c) + ((t3f.b(this.b) + ((t3f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
