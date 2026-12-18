// default package

/* loaded from: classes.dex */
public final class u8e implements pge {
    public static final u8e b = new u8e(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ u8e(byte b2) {
        this.a = b2;
    }

    @Override // pge
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return x8e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // pge
    public final fke zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!x8e.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (fke) x8e.d(cls.asSubclass(x8e.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
