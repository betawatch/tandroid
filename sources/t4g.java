// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t4g implements d6g {
    public static final t4g b = new t4g(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ t4g(byte b2) {
        this.a = b2;
    }

    @Override // d6g
    public final s6g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!v4g.class.isAssignableFrom(cls)) {
                    nn6.k("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (s6g) v4g.k(cls.asSubclass(v4g.class)).h(3, null);
                } catch (Exception e) {
                    nhc.k("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // d6g
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return v4g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
