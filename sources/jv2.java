// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jv2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public jv2(float f, int i, long j) {
        evh.f(j > 0);
        evh.f(f > 0.0f);
        evh.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final jv2 a() {
        return new jv2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
