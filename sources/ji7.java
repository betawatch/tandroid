// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ji7 implements rg7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ji7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ji7.class == obj.getClass()) {
            ji7 ji7Var = (ji7) obj;
            if (this.a == ji7Var.a && this.b == ji7Var.b && this.c == ji7Var.c && this.d == ji7Var.d && this.e == ji7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return vd4.h(this.e) + ((vd4.h(this.d) + ((vd4.h(this.c) + ((vd4.h(this.b) + ((vd4.h(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
