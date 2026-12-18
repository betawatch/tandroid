// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gx2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public gx2(float f, int i, long j) {
        nif.f(j > 0);
        nif.f(f > 0.0f);
        nif.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final gx2 a() {
        return new gx2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
