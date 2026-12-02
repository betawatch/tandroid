// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
