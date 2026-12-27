// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ay2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public ay2(float f, int i, long j) {
        v2h.f(j > 0);
        v2h.f(f > 0.0f);
        v2h.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final ay2 a() {
        return new ay2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
