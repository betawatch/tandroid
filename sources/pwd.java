// default package

/* loaded from: classes.dex */
public final class pwd implements l4e {
    public static final pwd b = new pwd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ pwd(byte b2) {
        this.a = b2;
    }

    @Override // l4e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return swd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // l4e
    public final b8e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!swd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (b8e) swd.d(cls.asSubclass(swd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
