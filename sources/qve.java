// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qve implements d2f {
    public static final qve b = new qve(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ qve(byte b2) {
        this.a = b2;
    }

    @Override // d2f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return nve.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // d2f
    public final s4f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!nve.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (s4f) nve.f(cls.asSubclass(nve.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
