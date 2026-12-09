// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class j45 {
    public static final j45 c = new j45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public j45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            jh6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
