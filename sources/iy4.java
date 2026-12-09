// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iy4 implements ba7 {
    public static final iy4 b = new iy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ iy4(byte b2) {
        this.a = b2;
    }

    @Override // ba7
    public final cb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!ly4.class.isAssignableFrom(cls)) {
                    jh6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (cb9) ly4.d(cls.asSubclass(ly4.class)).c(3);
                } catch (Exception e) {
                    ffc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ba7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ly4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
