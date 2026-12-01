// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0b implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ohc c;
    public final /* synthetic */ vhc d;

    public /* synthetic */ n0b(vhc vhcVar, boolean[] zArr, ohc ohcVar) {
        this.d = vhcVar;
        this.b = zArr;
        this.c = ohcVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vhc vhcVar = this.d;
        ohc ohcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                ohcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                ohcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n0b(boolean[] zArr, ohc ohcVar, vhc vhcVar) {
        this.b = zArr;
        this.c = ohcVar;
        this.d = vhcVar;
    }
}
