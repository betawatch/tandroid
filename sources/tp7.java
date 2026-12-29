// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tp7 implements mn7 {
    public final long a;
    public final long b;
    public final long c;

    public tp7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp7)) {
            return false;
        }
        tp7 tp7Var = (tp7) obj;
        return this.a == tp7Var.a && this.b == tp7Var.b && this.c == tp7Var.c;
    }

    public final int hashCode() {
        return yuh.b(this.c) + ((yuh.b(this.b) + ((yuh.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public tp7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
