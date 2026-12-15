// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l5b implements vmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vmc c;
    public final /* synthetic */ cnc d;

    public /* synthetic */ l5b(cnc cncVar, boolean[] zArr, vmc vmcVar) {
        this.d = cncVar;
        this.b = zArr;
        this.c = vmcVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cnc cncVar = this.d;
        vmc vmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                vmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                vmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l5b(boolean[] zArr, vmc vmcVar, cnc cncVar) {
        this.b = zArr;
        this.c = vmcVar;
        this.d = cncVar;
    }
}
