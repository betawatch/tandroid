// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class oa5 {
    public static final oa5 c = new oa5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public oa5(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            no6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
