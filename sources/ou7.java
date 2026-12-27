// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ou7 implements ws7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ou7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ou7.class == obj.getClass()) {
            ou7 ou7Var = (ou7) obj;
            if (this.a == ou7Var.a && this.b == ou7Var.b && this.c == ou7Var.c && this.d == ou7Var.d && this.e == ou7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return czg.b(this.e) + ((czg.b(this.d) + ((czg.b(this.c) + ((czg.b(this.b) + ((czg.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
