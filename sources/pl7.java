// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pl7 implements xj7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public pl7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pl7.class == obj.getClass()) {
            pl7 pl7Var = (pl7) obj;
            if (this.a == pl7Var.a && this.b == pl7Var.b && this.c == pl7Var.c && this.d == pl7Var.d && this.e == pl7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return qze.b(this.e) + ((qze.b(this.d) + ((qze.b(this.c) + ((qze.b(this.b) + ((qze.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}
