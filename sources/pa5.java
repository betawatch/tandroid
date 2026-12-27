// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pa5 {
    public static final pa5 c = new pa5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public pa5(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            po6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
