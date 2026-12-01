// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd3 implements okb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // okb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (y27) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    vka.k(e);
                    return null;
                }
            case 1:
                return (kd3) obj;
            case 2:
                return (se3) obj;
            case 3:
                return (ud3) obj;
            default:
                return (iw9) obj;
        }
    }
}
