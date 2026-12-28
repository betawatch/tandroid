// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tgi implements dii {
    public static final tgi b = new tgi(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ tgi(byte b2) {
        this.a = b2;
    }

    @Override // dii
    public final sii zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!vgi.class.isAssignableFrom(cls)) {
                    ji6.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (sii) vgi.k(cls.asSubclass(vgi.class)).h(3, null);
                } catch (Exception e) {
                    wte.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // dii
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return vgi.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
