// default package

/* loaded from: classes.dex */
public final class bae implements whe {
    public static final bae b = new bae(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ bae(byte b2) {
        this.a = b2;
    }

    @Override // whe
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return eae.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // whe
    public final nle zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!eae.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (nle) eae.d(cls.asSubclass(eae.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
