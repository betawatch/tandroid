// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class j45 {
    public static final j45 c = new j45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public j45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ih6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
