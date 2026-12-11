// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pe3 implements vnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pe3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vnb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (a57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    sma.l(e);
                    return null;
                }
            case 1:
                return (me3) obj;
            case 2:
                return (uf3) obj;
            case 3:
                return (we3) obj;
            default:
                return (dz9) obj;
        }
    }
}
