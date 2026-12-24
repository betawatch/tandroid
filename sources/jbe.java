// default package

/* loaded from: classes.dex */
public final class jbe implements fje {
    public static final jbe b = new jbe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ jbe(byte b2) {
        this.a = b2;
    }

    @Override // fje
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return mbe.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // fje
    public final vme zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!mbe.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (vme) mbe.d(cls.asSubclass(mbe.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
