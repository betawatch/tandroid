// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc3 implements cib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qc3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cib
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (y07) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    eu9.l(e);
                    return null;
                }
            case 1:
                return (nc3) obj;
            case 2:
                return (ud3) obj;
            case 3:
                return (xc3) obj;
            default:
                return (xt9) obj;
        }
    }
}
