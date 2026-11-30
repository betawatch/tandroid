// default package

/* loaded from: classes.dex */
public final class gqd implements cyd {
    public static final gqd b = new gqd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ gqd(byte b2) {
        this.a = b2;
    }

    @Override // cyd
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return jqd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // cyd
    public final s1e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!jqd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (s1e) jqd.d(cls.asSubclass(jqd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
