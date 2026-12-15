// default package

/* loaded from: classes.dex */
public final class kyd implements g6e {
    public static final kyd b = new kyd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ kyd(byte b2) {
        this.a = b2;
    }

    @Override // g6e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return nyd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // g6e
    public final w9e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!nyd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (w9e) nyd.d(cls.asSubclass(nyd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
