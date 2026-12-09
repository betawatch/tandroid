// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class re3 implements znb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ re3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // znb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (m57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    zma.k(e);
                    return null;
                }
            case 1:
                return (oe3) obj;
            case 2:
                return (vf3) obj;
            case 3:
                return (ye3) obj;
            default:
                return (mz9) obj;
        }
    }
}
