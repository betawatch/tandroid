// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p0d {
    public float a;
    public float b;
    public long c;
    public long d;
    public short e;
    public k93 f;

    public final boolean a(long j) {
        long j2 = this.e;
        return j2 > 0 && j - this.c < this.d + j2;
    }

    public final void b(float f) {
        this.b = f;
        this.a = f;
        this.e = (short) 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public final void c(long j, float f, long j2, long j3, k93 k93Var) {
        this.a = d(j);
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = (int) j3;
        this.f = k93Var;
    }

    public final float d(long j) {
        long j2 = this.e;
        if (j2 <= 0) {
            return this.b;
        }
        long j3 = (j - this.c) - this.d;
        if (j3 <= 0) {
            return this.a;
        }
        if (j3 >= j2) {
            this.e = (short) 0;
            return this.b;
        }
        float f = this.a;
        return (this.f.getInterpolation(j3 / j2) * (this.b - f)) + f;
    }
}
