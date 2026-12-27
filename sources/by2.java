// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class by2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public by2(float f, int i, long j) {
        i4h.f(j > 0);
        i4h.f(f > 0.0f);
        i4h.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final by2 a() {
        return new by2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
