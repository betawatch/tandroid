// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd1 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ plb b;

    public /* synthetic */ jd1(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        plb plbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                plbVar.setPeriod(num.intValue());
                cnc cncVar = plbVar.B1;
                if (cncVar != null) {
                    cncVar.a(num);
                    break;
                }
                break;
            default:
                cnc cncVar2 = plbVar.C1;
                if (cncVar2 != null) {
                    cncVar2.a(num);
                    break;
                }
                break;
        }
    }
}
