// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                    pf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (zrf) cqf.k(cls.asSubclass(cqf.class)).h(3, null);
                } catch (Exception e) {
                    rkc.f("Unable to get message info for ".concat(cls.getName()), e);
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
