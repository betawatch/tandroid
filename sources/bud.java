// default package

/* loaded from: classes.dex */
public final class bud implements x1e {
    public static final bud b = new bud(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ bud(byte b2) {
        this.a = b2;
    }

    @Override // x1e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return eud.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // x1e
    public final n5e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!eud.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (n5e) eud.d(cls.asSubclass(eud.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
