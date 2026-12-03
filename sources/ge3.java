// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge3 implements hlb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hlb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (q37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    bqa.k(e);
                    return null;
                }
            case 1:
                return (de3) obj;
            case 2:
                return (lf3) obj;
            case 3:
                return (ne3) obj;
            default:
                return (xw9) obj;
        }
    }
}
