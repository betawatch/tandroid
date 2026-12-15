// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ne8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nmb b;

    public /* synthetic */ ne8(nmb nmbVar, byte b) {
        this.a = b;
        this.b = nmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        nmb nmbVar = this.b;
        switch (b) {
            case 0:
                nmbVar.U();
                break;
            case 1:
                nmbVar.d0 = true;
                nmbVar.k(true);
                break;
            case 2:
                if (nmbVar.G != null) {
                    cmb cmbVar = nmbVar.w;
                    if (cmbVar != null) {
                        bp5.c = true;
                        cmbVar.setLayerType(2, null);
                    }
                    nmbVar.G.addListener(new wlb(nmbVar, b2));
                    nmbVar.G.setDuration(320L);
                    nmbVar.G.setInterpolator(f73.h);
                    nmbVar.G.start();
                    break;
                }
                break;
            case 3:
                nmbVar.w0 = null;
                nmbVar.U();
                break;
            case 4:
                nmbVar.P(true);
                break;
            case 5:
                nmbVar.W();
                kmb kmbVar = nmbVar.t0;
                ImageReceiver imageReceiver = kmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = kmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                nmbVar.i();
                break;
        }
    }
}
