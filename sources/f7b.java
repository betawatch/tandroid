// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f7b implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vpc c;
    public final /* synthetic */ cqc d;

    public /* synthetic */ f7b(cqc cqcVar, boolean[] zArr, vpc vpcVar) {
        this.d = cqcVar;
        this.b = zArr;
        this.c = vpcVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cqc cqcVar = this.d;
        vpc vpcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                vpcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                vpcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f7b(boolean[] zArr, vpc vpcVar, cqc cqcVar) {
        this.b = zArr;
        this.c = vpcVar;
        this.d = cqcVar;
    }
}
