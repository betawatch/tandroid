// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qo7 implements lm7 {
    public final long a;
    public final long b;
    public final long c;

    public qo7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo7)) {
            return false;
        }
        qo7 qo7Var = (qo7) obj;
        return this.a == qo7Var.a && this.b == qo7Var.b && this.c == qo7Var.c;
    }

    public final int hashCode() {
        return h4f.b(this.c) + ((h4f.b(this.b) + ((h4f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
