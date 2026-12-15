// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vjb b;

    public /* synthetic */ mjb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vjb vjbVar = this.b;
        switch (b) {
            case 0:
                vjbVar.V = false;
                break;
            case 1:
                bkb bkbVar = vjbVar.a0;
                e41.h(bkbVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                vjbVar.w.setLoading(false);
                bkb bkbVar2 = vjbVar.a0;
                bkbVar2.A0();
                bkbVar2.h1.E(0);
                break;
            case 3:
                bkb bkbVar3 = vjbVar.a0;
                bkbVar3.C1 = 6;
                bkbVar3.h1.E(1);
                break;
            case 4:
                vjbVar.n.g(2);
                vjbVar.f.forceLayout();
                vjbVar.k();
                break;
            default:
                int i = vjbVar.a;
                bkb bkbVar4 = vjbVar.a0;
                if (i != 0) {
                    bkbVar4.onBackPressed();
                    break;
                } else {
                    bkbVar4.dismiss();
                    break;
                }
        }
    }
}
