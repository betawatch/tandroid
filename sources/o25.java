// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class o25 {
    public static final o25 c = new o25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public o25(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            nf6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
