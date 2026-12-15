// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i3f implements w9f {
    public static final i3f b = new i3f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ i3f(byte b2) {
        this.a = b2;
    }

    @Override // w9f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return f3f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // w9f
    public final kcf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!f3f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (kcf) f3f.f(cls.asSubclass(f3f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
