// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class p25 {
    public static final p25 c = new p25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public p25(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            of6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
