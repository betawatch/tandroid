// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gle {
    public float a;
    public float b;
    public long c;
    public long d;
    public short e;
    public d93 f;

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
    public final void c(long j, float f, long j2, long j3, d93 d93Var) {
        this.a = d(j);
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = (int) j3;
        this.f = d93Var;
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
