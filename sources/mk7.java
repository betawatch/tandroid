// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mk7 implements di7 {
    public final long a;
    public final long b;
    public final long c;

    public mk7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk7)) {
            return false;
        }
        mk7 mk7Var = (mk7) obj;
        return this.a == mk7Var.a && this.b == mk7Var.b && this.c == mk7Var.c;
    }

    public final int hashCode() {
        return pxe.b(this.c) + ((pxe.b(this.b) + ((pxe.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
