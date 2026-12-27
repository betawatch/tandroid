// default package

/* loaded from: classes.dex */
public final class ctf implements w0g {
    public static final ctf b = new ctf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ctf(byte b2) {
        this.a = b2;
    }

    @Override // w0g
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return ftf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // w0g
    public final n4g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!ftf.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (n4g) ftf.d(cls.asSubclass(ftf.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
