// default package

/* loaded from: classes.dex */
public final class sog implements nwg {
    public static final sog b = new sog(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ sog(byte b2) {
        this.a = b2;
    }

    @Override // nwg
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return vog.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // nwg
    public final d0h zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!vog.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (d0h) vog.d(cls.asSubclass(vog.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
