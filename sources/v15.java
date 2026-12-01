// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class v15 {
    public static final v15 c = new v15(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public v15(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ue6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
