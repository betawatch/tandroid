// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
