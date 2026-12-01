// default package

/* loaded from: classes.dex */
public final class ctd implements x0e {
    public static final ctd b = new ctd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ctd(byte b2) {
        this.a = b2;
    }

    @Override // x0e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return ftd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // x0e
    public final o4e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!ftd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (o4e) ftd.d(cls.asSubclass(ftd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
