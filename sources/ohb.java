// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ohb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;

    public /* synthetic */ ohb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                xhbVar.b0 = false;
                break;
            case 1:
                cib cibVar = xhbVar.d0;
                n41.h(cibVar.c);
                super/*dz0*/.dismiss();
                break;
            case 2:
                xhbVar.w.setLoading(false);
                cib cibVar2 = xhbVar.d0;
                cibVar2.B0();
                cibVar2.k1.E(0);
                break;
            case 3:
                cib cibVar3 = xhbVar.d0;
                cibVar3.F1 = 6;
                cibVar3.k1.E(1);
                break;
            case 4:
                xhbVar.n.g(2);
                xhbVar.f.forceLayout();
                xhbVar.k();
                break;
            default:
                int i = xhbVar.a;
                cib cibVar4 = xhbVar.d0;
                if (i != 0) {
                    cibVar4.onBackPressed();
                    break;
                } else {
                    cibVar4.dismiss();
                    break;
                }
        }
    }
}
