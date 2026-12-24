// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t6f implements gdf {
    public static final t6f b = new t6f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ t6f(byte b2) {
        this.a = b2;
    }

    @Override // gdf
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return q6f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // gdf
    public final vff zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!q6f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (vff) q6f.f(cls.asSubclass(q6f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
