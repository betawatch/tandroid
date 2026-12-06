// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ey4 implements w87 {
    public static final ey4 b = new ey4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ey4(byte b2) {
        this.a = b2;
    }

    @Override // w87
    public final x99 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!hy4.class.isAssignableFrom(cls)) {
                    eg6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (x99) hy4.d(cls.asSubclass(hy4.class)).c(3);
                } catch (Exception e) {
                    lec.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // w87
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return hy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
