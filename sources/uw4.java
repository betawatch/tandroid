// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class uw4 implements l77 {
    public static final uw4 b = new uw4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ uw4(byte b2) {
        this.a = b2;
    }

    @Override // l77
    public final n79 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!xw4.class.isAssignableFrom(cls)) {
                    te6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (n79) xw4.d(cls.asSubclass(xw4.class)).c(3);
                } catch (Exception e) {
                    nic.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // l77
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return xw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
