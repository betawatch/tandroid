// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class jsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssb b;

    public /* synthetic */ jsb(ssb ssbVar, byte b) {
        this.a = b;
        this.b = ssbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ssb ssbVar = this.b;
        switch (b) {
            case 0:
                ssbVar.b0 = false;
                break;
            case 1:
                ysb ysbVar = ssbVar.d0;
                u51.h(ysbVar.c);
                super/*h01*/.dismiss();
                break;
            case 2:
                ssbVar.w.setLoading(false);
                ysb ysbVar2 = ssbVar.d0;
                ysbVar2.B0();
                ysbVar2.k1.E(0);
                break;
            case 3:
                ysb ysbVar3 = ssbVar.d0;
                ysbVar3.F1 = 6;
                ysbVar3.k1.E(1);
                break;
            case 4:
                ssbVar.n.g(2);
                ssbVar.f.forceLayout();
                ssbVar.k();
                break;
            default:
                int i = ssbVar.a;
                ysb ysbVar4 = ssbVar.d0;
                if (i != 0) {
                    ysbVar4.onBackPressed();
                    break;
                } else {
                    ysbVar4.dismiss();
                    break;
                }
        }
    }
}
