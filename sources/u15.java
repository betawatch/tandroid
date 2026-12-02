// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
