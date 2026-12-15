// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd1 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ klb b;

    public /* synthetic */ jd1(klb klbVar, byte b) {
        this.a = b;
        this.b = klbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        klb klbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                klbVar.setPeriod(num.intValue());
                xmc xmcVar = klbVar.B1;
                if (xmcVar != null) {
                    xmcVar.a(num);
                    break;
                }
                break;
            default:
                xmc xmcVar2 = klbVar.C1;
                if (xmcVar2 != null) {
                    xmcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
