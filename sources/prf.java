// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class prf implements zsf {
    public static final prf b = new prf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ prf(byte b2) {
        this.a = b2;
    }

    @Override // zsf
    public final otf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!rrf.class.isAssignableFrom(cls)) {
                    zf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (otf) rrf.k(cls.asSubclass(rrf.class)).h(3, null);
                } catch (Exception e) {
                    ucc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // zsf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return rrf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
