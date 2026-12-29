// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nki implements xli {
    public static final nki b = new nki(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ nki(byte b2) {
        this.a = b2;
    }

    @Override // xli
    public final mmi zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!pki.class.isAssignableFrom(cls)) {
                    ej6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (mmi) pki.k(cls.asSubclass(pki.class)).h(3, null);
                } catch (Exception e) {
                    cze.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // xli
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return pki.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
