// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class c85 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;

    public /* synthetic */ c85(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                jmcVar.a((w85) obj, (String) obj2);
                break;
            default:
                jmcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
