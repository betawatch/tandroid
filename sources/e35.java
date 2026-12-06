// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class e35 {
    public static final e35 c = new e35(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public e35(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            eg6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
