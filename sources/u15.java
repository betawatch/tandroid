// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
