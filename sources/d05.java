// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class d05 {
    public static final d05 b = new d05(Float.POSITIVE_INFINITY);
    public final float a;

    public d05(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            kr5.i("epsY must be >= 0");
            throw null;
        }
        this.a = f;
    }
}
