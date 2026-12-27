// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mqh implements wrh {
    public static final mqh b = new mqh(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ mqh(byte b2) {
        this.a = b2;
    }

    @Override // wrh
    public final lsh zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!oqh.class.isAssignableFrom(cls)) {
                    po6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (lsh) oqh.k(cls.asSubclass(oqh.class)).h(3, null);
                } catch (Exception e) {
                    zwd.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // wrh
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return oqh.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
