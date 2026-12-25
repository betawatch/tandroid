// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hy2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public hy2(float f, int i, long j) {
        tjf.f(j > 0);
        tjf.f(f > 0.0f);
        tjf.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final hy2 a() {
        return new hy2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
