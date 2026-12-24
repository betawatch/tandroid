// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class i55 {
    public static final i55 c = new i55(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public i55(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            vi6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
