// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class do7 implements lm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public do7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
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
        if (obj != null && do7.class == obj.getClass()) {
            do7 do7Var = (do7) obj;
            if (this.a == do7Var.a && this.b == do7Var.b && this.c == do7Var.c && this.d == do7Var.d && this.e == do7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return h4f.b(this.e) + ((h4f.b(this.d) + ((h4f.b(this.c) + ((h4f.b(this.b) + ((h4f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
