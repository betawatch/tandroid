// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class px4 implements f87 {
    public static final px4 b = new px4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ px4(byte b2) {
        this.a = b2;
    }

    @Override // f87
    public final f89 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!sx4.class.isAssignableFrom(cls)) {
                    of6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (f89) sx4.d(cls.asSubclass(sx4.class)).c(3);
                } catch (Exception e) {
                    rkc.f("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // f87
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return sx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
