// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class aqf implements krf {
    public static final aqf b = new aqf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ aqf(byte b2) {
        this.a = b2;
    }

    @Override // krf
    public final zrf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!cqf.class.isAssignableFrom(cls)) {
                    nf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (zrf) cqf.k(cls.asSubclass(cqf.class)).h(3, null);
                } catch (Exception e) {
                    qkc.f("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // krf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return cqf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
