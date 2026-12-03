// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                pl.r(ppaVar);
                pl.f3(ppaVar, 350L);
                break;
        }
    }
}
