// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class m95 {
    public static final m95 c = new m95(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public m95(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            nn6.k("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
