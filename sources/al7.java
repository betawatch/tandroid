// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class al7 implements ej7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public al7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // ej7
    public final jq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && al7.class == obj.getClass()) {
            al7 al7Var = (al7) obj;
            if (this.a == al7Var.a && this.b == al7Var.b && this.c == al7Var.c && this.d == al7Var.d && this.e == al7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return tye.b(this.e) + ((tye.b(this.d) + ((tye.b(this.c) + ((tye.b(this.b) + ((tye.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}
