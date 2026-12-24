// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fp7 implements nn7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public fp7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fp7.class == obj.getClass()) {
            fp7 fp7Var = (fp7) obj;
            if (this.a == fp7Var.a && this.b == fp7Var.b && this.c == fp7Var.c && this.d == fp7Var.d && this.e == fp7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return m7f.b(this.e) + ((m7f.b(this.d) + ((m7f.b(this.c) + ((m7f.b(this.b) + ((m7f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
