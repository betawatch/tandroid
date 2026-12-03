// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class he3 implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ he3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ilb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (s37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    cqa.k(e);
                    return null;
                }
            case 1:
                return (ee3) obj;
            case 2:
                return (mf3) obj;
            case 3:
                return (oe3) obj;
            default:
                return (yw9) obj;
        }
    }
}
