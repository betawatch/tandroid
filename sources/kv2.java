// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kv2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public kv2(float f, int i, long j) {
        wyh.f(j > 0);
        wyh.f(f > 0.0f);
        wyh.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final kv2 a() {
        return new kv2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
