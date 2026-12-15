// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class luf implements vvf {
    public static final luf b = new luf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ luf(byte b2) {
        this.a = b2;
    }

    @Override // vvf
    public final kwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!nuf.class.isAssignableFrom(cls)) {
                    hi6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (kwf) nuf.k(cls.asSubclass(nuf.class)).h(3, null);
                } catch (Exception e) {
                    pfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // vvf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return nuf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
