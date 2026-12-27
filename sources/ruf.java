// default package

/* loaded from: classes.dex */
public final class ruf implements l2g {
    public static final ruf b = new ruf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ruf(byte b2) {
        this.a = b2;
    }

    @Override // l2g
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return uuf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // l2g
    public final c6g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!uuf.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (c6g) uuf.d(cls.asSubclass(uuf.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
