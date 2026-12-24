// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s6f implements fdf {
    public static final s6f b = new s6f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ s6f(byte b2) {
        this.a = b2;
    }

    @Override // fdf
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return p6f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // fdf
    public final uff zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!p6f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (uff) p6f.f(cls.asSubclass(p6f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
