// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ahb b;

    public /* synthetic */ rgb(ahb ahbVar, byte b) {
        this.a = b;
        this.b = ahbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ahb ahbVar = this.b;
        switch (b) {
            case 0:
                ahbVar.V = false;
                break;
            case 1:
                fhb fhbVar = ahbVar.a0;
                u31.h(fhbVar.c);
                super/*ly0*/.dismiss();
                break;
            case 2:
                ahbVar.w.setLoading(false);
                fhb fhbVar2 = ahbVar.a0;
                fhbVar2.A0();
                fhbVar2.h1.D(0);
                break;
            case 3:
                fhb fhbVar3 = ahbVar.a0;
                fhbVar3.C1 = 6;
                fhbVar3.h1.D(1);
                break;
            case 4:
                ahbVar.n.g(2);
                ahbVar.f.forceLayout();
                ahbVar.k();
                break;
            default:
                int i = ahbVar.a;
                fhb fhbVar4 = ahbVar.a0;
                if (i != 0) {
                    fhbVar4.onBackPressed();
                    break;
                } else {
                    fhbVar4.dismiss();
                    break;
                }
        }
    }
}
