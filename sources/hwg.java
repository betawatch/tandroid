// default package

/* loaded from: classes.dex */
public final class hwg implements b4h {
    public static final hwg b = new hwg(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ hwg(byte b2) {
        this.a = b2;
    }

    @Override // b4h
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return kwg.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // b4h
    public final r7h zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!kwg.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (r7h) kwg.d(cls.asSubclass(kwg.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
