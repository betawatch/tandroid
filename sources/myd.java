// default package

/* loaded from: classes.dex */
public final class myd implements i6e {
    public static final myd b = new myd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ myd(byte b2) {
        this.a = b2;
    }

    @Override // i6e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return pyd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // i6e
    public final y9e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!pyd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (y9e) pyd.d(cls.asSubclass(pyd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
