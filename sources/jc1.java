// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jc1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lgb b;

    public /* synthetic */ jc1(lgb lgbVar, byte b) {
        this.a = b;
        this.b = lgbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        lgb lgbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                lgbVar.setPeriod(num.intValue());
                vhc vhcVar = lgbVar.B1;
                if (vhcVar != null) {
                    vhcVar.a(num);
                    break;
                }
                break;
            default:
                vhc vhcVar2 = lgbVar.C1;
                if (vhcVar2 != null) {
                    vhcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
