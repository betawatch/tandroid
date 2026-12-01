// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class apf implements kqf {
    public static final apf b = new apf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ apf(byte b2) {
        this.a = b2;
    }

    @Override // kqf
    public final zqf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!cpf.class.isAssignableFrom(cls)) {
                    ue6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (zqf) cpf.k(cls.asSubclass(cpf.class)).h(3, null);
                } catch (Exception e) {
                    kic.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // kqf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return cpf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
