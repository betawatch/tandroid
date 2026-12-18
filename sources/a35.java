// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a35 implements fg7 {
    public static final a35 b = new a35(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ a35(byte b2) {
        this.a = b2;
    }

    @Override // fg7
    public final wi9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!d35.class.isAssignableFrom(cls)) {
                    nn6.k("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (wi9) d35.d(cls.asSubclass(d35.class)).c(3);
                } catch (Exception e) {
                    nhc.k("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // fg7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return d35.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
