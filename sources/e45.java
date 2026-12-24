// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e45 implements rh7 {
    public static final e45 b = new e45(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ e45(byte b2) {
        this.a = b2;
    }

    @Override // rh7
    public final rk9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!h45.class.isAssignableFrom(cls)) {
                    wo6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (rk9) h45.d(cls.asSubclass(h45.class)).c(3);
                } catch (Exception e) {
                    w5c.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // rh7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return h45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
