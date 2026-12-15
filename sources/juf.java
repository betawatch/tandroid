// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class juf implements tvf {
    public static final juf b = new juf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ juf(byte b2) {
        this.a = b2;
    }

    @Override // tvf
    public final iwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!luf.class.isAssignableFrom(cls)) {
                    gi6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (iwf) luf.k(cls.asSubclass(luf.class)).h(3, null);
                } catch (Exception e) {
                    nfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // tvf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return luf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
