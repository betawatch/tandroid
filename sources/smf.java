// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class smf implements cof {
    public static final smf b = new smf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ smf(byte b2) {
        this.a = b2;
    }

    @Override // cof
    public final rof zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!umf.class.isAssignableFrom(cls)) {
                    no5.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (rof) umf.k(cls.asSubclass(umf.class)).h(3, null);
                } catch (Exception e) {
                    okb.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // cof
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return umf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
