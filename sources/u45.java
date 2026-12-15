// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class u45 {
    public static final u45 c = new u45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ei6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
