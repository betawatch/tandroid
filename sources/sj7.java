// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sj7 implements wh7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public sj7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sj7.class == obj.getClass()) {
            sj7 sj7Var = (sj7) obj;
            if (this.a == sj7Var.a && this.b == sj7Var.b && this.c == sj7Var.c && this.d == sj7Var.d && this.e == sj7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return dwe.b(this.e) + ((dwe.b(this.d) + ((dwe.b(this.c) + ((dwe.b(this.b) + ((dwe.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
