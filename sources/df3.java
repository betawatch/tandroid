// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class df3 implements rpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rpb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (z57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    kja.l(e);
                    return null;
                }
            case 1:
                return (af3) obj;
            case 2:
                return (hg3) obj;
            case 3:
                return (kf3) obj;
            default:
                return (m0a) obj;
        }
    }
}
