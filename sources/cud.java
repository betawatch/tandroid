// default package

/* loaded from: classes.dex */
public final class cud implements y1e {
    public static final cud b = new cud(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ cud(byte b2) {
        this.a = b2;
    }

    @Override // y1e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return fud.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // y1e
    public final o5e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!fud.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (o5e) fud.d(cls.asSubclass(fud.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
