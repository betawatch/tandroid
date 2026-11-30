// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gmf implements qnf {
    public static final gmf b = new gmf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ gmf(byte b2) {
        this.a = b2;
    }

    @Override // qnf
    public final fof zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!imf.class.isAssignableFrom(cls)) {
                    kr5.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (fof) imf.k(cls.asSubclass(imf.class)).h(3, null);
                } catch (Exception e) {
                    wtb.j("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // qnf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return imf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
