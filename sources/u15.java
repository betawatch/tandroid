// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class u15 {
    public static final u15 c = new u15(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u15(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            te6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
