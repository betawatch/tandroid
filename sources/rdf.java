// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rdf implements fkf {
    public static final rdf b = new rdf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rdf(byte b2) {
        this.a = b2;
    }

    @Override // fkf
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return odf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // fkf
    public final smf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!odf.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (smf) odf.f(cls.asSubclass(odf.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
