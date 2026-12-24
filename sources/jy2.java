// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jy2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public jy2(float f, int i, long j) {
        alf.f(j > 0);
        alf.f(f > 0.0f);
        alf.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final jy2 a() {
        return new jy2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
