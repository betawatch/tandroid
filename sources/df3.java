// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class df3 implements gpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gpb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (v57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    gja.l(e);
                    return null;
                }
            case 1:
                return (af3) obj;
            case 2:
                return (hg3) obj;
            case 3:
                return (kf3) obj;
            default:
                return (i0a) obj;
        }
    }
}
