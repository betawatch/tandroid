// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ta5 {
    public static final ta5 c = new ta5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public ta5(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            to6.k("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
