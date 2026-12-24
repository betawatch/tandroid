// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class egf implements smf {
    public static final egf b = new egf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ egf(byte b2) {
        this.a = b2;
    }

    @Override // smf
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return bgf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // smf
    public final fpf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!bgf.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (fpf) bgf.f(cls.asSubclass(bgf.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
