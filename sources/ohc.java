// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ohc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ ohc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                thcVar.dismiss();
                break;
            default:
                thcVar.e2 = (String) obj;
                ppa ppaVar = thcVar.l2;
                ol.r(ppaVar);
                ol.e3(ppaVar, 350L);
                break;
        }
    }
}
