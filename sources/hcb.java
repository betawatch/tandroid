// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rcb b;

    public /* synthetic */ hcb(rcb rcbVar, byte b) {
        this.a = b;
        this.b = rcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rcb rcbVar = this.b;
        switch (b) {
            case 0:
                rcbVar.V = false;
                break;
            case 1:
                wcb wcbVar = rcbVar.a0;
                v31.h(wcbVar.c);
                super/*my0*/.dismiss();
                break;
            case 2:
                rcbVar.w.setLoading(false);
                wcb wcbVar2 = rcbVar.a0;
                wcbVar2.G0();
                wcbVar2.l1.F(0);
                break;
            case 3:
                wcb wcbVar3 = rcbVar.a0;
                wcbVar3.G1 = 6;
                wcbVar3.l1.F(1);
                break;
            case 4:
                rcbVar.n.g(2);
                rcbVar.f.forceLayout();
                rcbVar.k();
                break;
            default:
                int i = rcbVar.a;
                wcb wcbVar4 = rcbVar.a0;
                if (i != 0) {
                    wcbVar4.onBackPressed();
                    break;
                } else {
                    wcbVar4.dismiss();
                    break;
                }
        }
    }
}
