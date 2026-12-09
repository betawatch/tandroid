// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class osf implements ytf {
    public static final osf b = new osf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ osf(byte b2) {
        this.a = b2;
    }

    @Override // ytf
    public final nuf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!qsf.class.isAssignableFrom(cls)) {
                    jh6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (nuf) qsf.k(cls.asSubclass(qsf.class)).h(3, null);
                } catch (Exception e) {
                    ffc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ytf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return qsf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
