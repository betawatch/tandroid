// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uy4 implements ja7 {
    public static final uy4 b = new uy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ uy4(byte b2) {
        this.a = b2;
    }

    @Override // ja7
    public final ub9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!xy4.class.isAssignableFrom(cls)) {
                    ei6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (ub9) xy4.d(cls.asSubclass(xy4.class)).c(3);
                } catch (Exception e) {
                    gfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ja7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return xy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
