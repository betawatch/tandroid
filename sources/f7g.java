// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f7g implements p8g {
    public static final f7g b = new f7g(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ f7g(byte b2) {
        this.a = b2;
    }

    @Override // p8g
    public final e9g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!h7g.class.isAssignableFrom(cls)) {
                    wo6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (e9g) h7g.k(cls.asSubclass(h7g.class)).h(3, null);
                } catch (Exception e) {
                    w5c.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p8g
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return h7g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
