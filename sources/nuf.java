// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nuf implements xvf {
    public static final nuf b = new nuf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ nuf(byte b2) {
        this.a = b2;
    }

    @Override // xvf
    public final mwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!puf.class.isAssignableFrom(cls)) {
                    ji6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (mwf) puf.k(cls.asSubclass(puf.class)).h(3, null);
                } catch (Exception e) {
                    rfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // xvf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return puf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
