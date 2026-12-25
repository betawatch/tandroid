// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class su7 implements at7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public su7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && su7.class == obj.getClass()) {
            su7 su7Var = (su7) obj;
            if (this.a == su7Var.a && this.b == su7Var.b && this.c == su7Var.c && this.d == su7Var.d && this.e == su7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return bgf.b(this.e) + ((bgf.b(this.d) + ((bgf.b(this.c) + ((bgf.b(this.b) + ((bgf.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
