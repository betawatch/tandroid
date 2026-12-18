// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qzc {
    public float a;
    public float b;
    public long c;
    public long d;
    public short e;
    public i83 f;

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
    public final void c(long j, float f, long j2, long j3, i83 i83Var) {
        this.a = d(j);
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = (int) j3;
        this.f = i83Var;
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
