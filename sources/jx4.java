// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jx4 implements n77 {
    public static final jx4 b = new jx4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ jx4(byte b2) {
        this.a = b2;
    }

    @Override // n77
    public final v79 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!mx4.class.isAssignableFrom(cls)) {
                    qf6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (v79) mx4.d(cls.asSubclass(mx4.class)).c(3);
                } catch (Exception e) {
                    v8f.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // n77
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return mx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
