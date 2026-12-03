// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class q25 {
    public static final q25 c = new q25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public q25(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            pf6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
