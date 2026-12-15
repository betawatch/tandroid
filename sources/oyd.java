// default package

/* loaded from: classes.dex */
public final class oyd implements k6e {
    public static final oyd b = new oyd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ oyd(byte b2) {
        this.a = b2;
    }

    @Override // k6e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return ryd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // k6e
    public final aae zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!ryd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (aae) ryd.d(cls.asSubclass(ryd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
