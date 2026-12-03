// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ox4 implements e87 {
    public static final ox4 b = new ox4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ox4(byte b2) {
        this.a = b2;
    }

    @Override // e87
    public final e89 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!rx4.class.isAssignableFrom(cls)) {
                    nf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (e89) rx4.d(cls.asSubclass(rx4.class)).c(3);
                } catch (Exception e) {
                    qkc.f("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // e87
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return rx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
