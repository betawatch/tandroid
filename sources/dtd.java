// default package

/* loaded from: classes.dex */
public final class dtd implements y0e {
    public static final dtd b = new dtd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ dtd(byte b2) {
        this.a = b2;
    }

    @Override // y0e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return gtd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // y0e
    public final p4e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!gtd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (p4e) gtd.d(cls.asSubclass(gtd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
