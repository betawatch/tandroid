// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class keb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ueb b;

    public /* synthetic */ keb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                uebVar.V = false;
                break;
            case 1:
                zeb zebVar = uebVar.a0;
                h31.h(zebVar.c);
                super/*yx0*/.dismiss();
                break;
            case 2:
                uebVar.w.setLoading(false);
                zeb zebVar2 = uebVar.a0;
                zebVar2.A0();
                zebVar2.h1.E(0);
                break;
            case 3:
                zeb zebVar3 = uebVar.a0;
                zebVar3.C1 = 6;
                zebVar3.h1.E(1);
                break;
            case 4:
                uebVar.n.g(2);
                uebVar.f.forceLayout();
                uebVar.k();
                break;
            default:
                int i = uebVar.a;
                zeb zebVar4 = uebVar.a0;
                if (i != 0) {
                    zebVar4.onBackPressed();
                    break;
                } else {
                    zebVar4.dismiss();
                    break;
                }
        }
    }
}
