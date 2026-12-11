// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class an7 implements il7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public an7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && an7.class == obj.getClass()) {
            an7 an7Var = (an7) obj;
            if (this.a == an7Var.a && this.b == an7Var.b && this.c == an7Var.c && this.d == an7Var.d && this.e == an7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z1f.b(this.e) + ((z1f.b(this.d) + ((z1f.b(this.c) + ((z1f.b(this.b) + ((z1f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
