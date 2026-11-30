// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dv4 implements k57 {
    public static final dv4 b = new dv4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ dv4(byte b2) {
        this.a = b2;
    }

    @Override // k57
    public final d59 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!gv4.class.isAssignableFrom(cls)) {
                    kr5.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (d59) gv4.d(cls.asSubclass(gv4.class)).c(3);
                } catch (Exception e) {
                    wtb.j("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // k57
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return gv4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
