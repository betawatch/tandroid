// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ fa8(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.U();
                break;
            case 1:
                nhbVar.d0 = true;
                nhbVar.k(true);
                break;
            case 2:
                if (nhbVar.G != null) {
                    chb chbVar = nhbVar.w;
                    if (chbVar != null) {
                        tl5.c = true;
                        chbVar.setLayerType(2, null);
                    }
                    nhbVar.G.addListener(new wgb(nhbVar, b2));
                    nhbVar.G.setDuration(320L);
                    nhbVar.G.setInterpolator(q53.h);
                    nhbVar.G.start();
                    break;
                }
                break;
            case 3:
                nhbVar.w0 = null;
                nhbVar.U();
                break;
            case 4:
                nhbVar.P(true);
                break;
            case 5:
                nhbVar.W();
                khb khbVar = nhbVar.t0;
                ImageReceiver imageReceiver = khbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = khbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                nhbVar.h();
                break;
        }
    }
}
