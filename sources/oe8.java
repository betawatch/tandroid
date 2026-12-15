// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmb b;

    public /* synthetic */ oe8(qmb qmbVar, byte b) {
        this.a = b;
        this.b = qmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        qmb qmbVar = this.b;
        switch (b) {
            case 0:
                qmbVar.U();
                break;
            case 1:
                qmbVar.d0 = true;
                qmbVar.k(true);
                break;
            case 2:
                if (qmbVar.G != null) {
                    fmb fmbVar = qmbVar.w;
                    if (fmbVar != null) {
                        cp5.c = true;
                        fmbVar.setLayerType(2, null);
                    }
                    qmbVar.G.addListener(new zlb(qmbVar, b2));
                    qmbVar.G.setDuration(320L);
                    qmbVar.G.setInterpolator(f73.h);
                    qmbVar.G.start();
                    break;
                }
                break;
            case 3:
                qmbVar.w0 = null;
                qmbVar.U();
                break;
            case 4:
                qmbVar.P(true);
                break;
            case 5:
                qmbVar.W();
                nmb nmbVar = qmbVar.t0;
                ImageReceiver imageReceiver = nmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = nmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                qmbVar.i();
                break;
        }
    }
}
