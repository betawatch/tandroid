// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class frb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ prb b;

    public /* synthetic */ frb(prb prbVar, byte b) {
        this.a = b;
        this.b = prbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        prb prbVar = this.b;
        switch (b) {
            case 0:
                prbVar.b0 = false;
                break;
            case 1:
                urb urbVar = prbVar.d0;
                w41.h(urbVar.c);
                super/*jz0*/.dismiss();
                break;
            case 2:
                prbVar.w.setLoading(false);
                urb urbVar2 = prbVar.d0;
                urbVar2.A0();
                urbVar2.k1.E(0);
                break;
            case 3:
                urb urbVar3 = prbVar.d0;
                urbVar3.F1 = 6;
                urbVar3.k1.E(1);
                break;
            case 4:
                prbVar.n.g(2);
                prbVar.f.forceLayout();
                prbVar.k();
                break;
            default:
                int i = prbVar.a;
                urb urbVar4 = prbVar.d0;
                if (i != 0) {
                    urbVar4.onBackPressed();
                    break;
                } else {
                    urbVar4.dismiss();
                    break;
                }
        }
    }
}
