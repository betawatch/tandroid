// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class o65 {
    public static final o65 c = new o65(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public o65(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ej6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
