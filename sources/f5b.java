// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements jmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jmc c;
    public final /* synthetic */ qmc d;

    public /* synthetic */ f5b(qmc qmcVar, boolean[] zArr, jmc jmcVar) {
        this.d = qmcVar;
        this.b = zArr;
        this.c = jmcVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qmc qmcVar = this.d;
        jmc jmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                jmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                jmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f5b(boolean[] zArr, jmc jmcVar, qmc qmcVar) {
        this.b = zArr;
        this.c = jmcVar;
        this.d = qmcVar;
    }
}
