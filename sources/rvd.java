// default package

/* loaded from: classes.dex */
public final class rvd implements n3e {
    public static final rvd b = new rvd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rvd(byte b2) {
        this.a = b2;
    }

    @Override // n3e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return uvd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // n3e
    public final d7e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!uvd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (d7e) uvd.d(cls.asSubclass(uvd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
