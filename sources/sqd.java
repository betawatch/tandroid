// default package

/* loaded from: classes.dex */
public final class sqd implements pyd {
    public static final sqd b = new sqd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ sqd(byte b2) {
        this.a = b2;
    }

    @Override // pyd
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return vqd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // pyd
    public final f2e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!vqd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (f2e) vqd.d(cls.asSubclass(vqd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
