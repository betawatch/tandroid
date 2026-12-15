// default package

/* loaded from: classes.dex */
public final class ayd implements w5e {
    public static final ayd b = new ayd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ayd(byte b2) {
        this.a = b2;
    }

    @Override // w5e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return dyd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // w5e
    public final m9e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!dyd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (m9e) dyd.d(cls.asSubclass(dyd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
