// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qx4 implements g87 {
    public static final qx4 b = new qx4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ qx4(byte b2) {
        this.a = b2;
    }

    @Override // g87
    public final f89 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!tx4.class.isAssignableFrom(cls)) {
                    pf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (f89) tx4.d(cls.asSubclass(tx4.class)).c(3);
                } catch (Exception e) {
                    rkc.f("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // g87
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return tx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
