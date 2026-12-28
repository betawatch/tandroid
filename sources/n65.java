// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class n65 {
    public static final n65 c = new n65(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public n65(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ji6.l("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
