// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t2b implements yjc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yjc c;
    public final /* synthetic */ fkc d;

    public /* synthetic */ t2b(fkc fkcVar, boolean[] zArr, yjc yjcVar) {
        this.d = fkcVar;
        this.b = zArr;
        this.c = yjcVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fkc fkcVar = this.d;
        yjc yjcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                yjcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                yjcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t2b(boolean[] zArr, yjc yjcVar, fkc fkcVar) {
        this.b = zArr;
        this.c = yjcVar;
        this.d = fkcVar;
    }
}
