// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nhc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ nhc(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                shcVar.dismiss();
                break;
            default:
                shcVar.e2 = (String) obj;
                opa opaVar = shcVar.l2;
                ol.r(opaVar);
                ol.e3(opaVar, 350L);
                break;
        }
    }
}
