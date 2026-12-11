// default package

/* loaded from: classes.dex */
public final class iwd implements e4e {
    public static final iwd b = new iwd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ iwd(byte b2) {
        this.a = b2;
    }

    @Override // e4e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return lwd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // e4e
    public final u7e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!lwd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (u7e) lwd.d(cls.asSubclass(lwd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
