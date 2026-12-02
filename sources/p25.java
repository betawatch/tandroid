// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class p25 {
    public static final p25 c = new p25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public p25(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            of6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
