// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfb b;

    public /* synthetic */ pfb(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.b();
                break;
            case 1:
                rfbVar.a();
                break;
            default:
                p51 p51Var = rfbVar.d;
                tfb tfbVar = rfbVar.q;
                pfb pfbVar = rfbVar.p;
                hh7 hh7Var = rfbVar.b;
                if (!rfbVar.l) {
                    rfbVar.l = true;
                    hh7Var.f((int) rfbVar.k, rfbVar.c(), true);
                    long j = tfbVar.g;
                    int i = tfbVar.a;
                    tfbVar.g = j + rfbVar.k;
                    q28.f(i).k(q28.E3, new Object[0]);
                    rfbVar.k = 0L;
                    q28.f(i).k(q28.q1, Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()), hh7Var.k.reactions);
                }
                if (!rfbVar.m) {
                    rfbVar.m = true;
                    rfbVar.f.b = 5000L;
                    an.r(pfbVar);
                    an.i3(pfbVar, 5000L);
                    p51Var.k(true);
                    p51Var.w = pfbVar;
                }
                rfbVar.e.b.setText(rfbVar.d());
                break;
        }
    }
}
