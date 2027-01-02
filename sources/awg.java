// default package

/* loaded from: classes.dex */
public final class awg implements u3h {
    public static final awg b = new awg(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ awg(byte b2) {
        this.a = b2;
    }

    @Override // u3h
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return dwg.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // u3h
    public final k7h zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!dwg.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (k7h) dwg.d(cls.asSubclass(dwg.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
