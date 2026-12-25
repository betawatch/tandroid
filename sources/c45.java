// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c45 implements ch7 {
    public static final c45 b = new c45(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ c45(byte b2) {
        this.a = b2;
    }

    @Override // ch7
    public final qj9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!f45.class.isAssignableFrom(cls)) {
                    to6.k("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (qj9) f45.d(cls.asSubclass(f45.class)).c(3);
                } catch (Exception e) {
                    qac.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ch7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return f45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
