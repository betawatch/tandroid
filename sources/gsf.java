// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gsf implements qtf {
    public static final gsf b = new gsf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ gsf(byte b2) {
        this.a = b2;
    }

    @Override // qtf
    public final fuf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!isf.class.isAssignableFrom(cls)) {
                    ih6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (fuf) isf.k(cls.asSubclass(isf.class)).h(3, null);
                } catch (Exception e) {
                    odc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // qtf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return isf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
