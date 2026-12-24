// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dz4 implements rb7 {
    public static final dz4 b = new dz4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ dz4(byte b2) {
        this.a = b2;
    }

    @Override // rb7
    public final wd9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!gz4.class.isAssignableFrom(cls)) {
                    vi6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (wd9) gz4.d(cls.asSubclass(gz4.class)).c(3);
                } catch (Exception e) {
                    xhc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // rb7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return gz4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
