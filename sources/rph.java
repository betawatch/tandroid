// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rph implements fwh {
    public static final rph b = new rph(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rph(byte b2) {
        this.a = b2;
    }

    @Override // fwh
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return oph.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // fwh
    public final tyh zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!oph.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (tyh) oph.f(cls.asSubclass(oph.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
