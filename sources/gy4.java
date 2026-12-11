// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gy4 implements o97 {
    public static final gy4 b = new gy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ gy4(byte b2) {
        this.a = b2;
    }

    @Override // o97
    public final ta9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!jy4.class.isAssignableFrom(cls)) {
                    ih6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (ta9) jy4.d(cls.asSubclass(jy4.class)).c(3);
                } catch (Exception e) {
                    odc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // o97
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return jy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
