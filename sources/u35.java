// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class u35 {
    public static final u35 c = new u35(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u35(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            qf6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
