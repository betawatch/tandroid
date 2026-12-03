// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bqf implements lrf {
    public static final bqf b = new bqf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ bqf(byte b2) {
        this.a = b2;
    }

    @Override // lrf
    public final asf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!dqf.class.isAssignableFrom(cls)) {
                    of6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (asf) dqf.k(cls.asSubclass(dqf.class)).h(3, null);
                } catch (Exception e) {
                    rkc.f("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // lrf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return dqf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
