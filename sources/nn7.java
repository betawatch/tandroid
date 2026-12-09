// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nn7 implements vl7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public nn7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nn7.class == obj.getClass()) {
            nn7 nn7Var = (nn7) obj;
            if (this.a == nn7Var.a && this.b == nn7Var.b && this.c == nn7Var.c && this.d == nn7Var.d && this.e == nn7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return i2f.b(this.e) + ((i2f.b(this.d) + ((i2f.b(this.c) + ((i2f.b(this.b) + ((i2f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}
