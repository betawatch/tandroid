// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd1 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlb b;

    public /* synthetic */ jd1(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        dlb dlbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dlbVar.setPeriod(num.intValue());
                qmc qmcVar = dlbVar.B1;
                if (qmcVar != null) {
                    qmcVar.a(num);
                    break;
                }
                break;
            default:
                qmc qmcVar2 = dlbVar.C1;
                if (qmcVar2 != null) {
                    qmcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
