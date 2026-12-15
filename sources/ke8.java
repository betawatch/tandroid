// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ke8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmb b;

    public /* synthetic */ ke8(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                gmbVar.U();
                break;
            case 1:
                gmbVar.d0 = true;
                gmbVar.k(true);
                break;
            case 2:
                if (gmbVar.G != null) {
                    vlb vlbVar = gmbVar.w;
                    if (vlbVar != null) {
                        zo5.c = true;
                        vlbVar.setLayerType(2, null);
                    }
                    gmbVar.G.addListener(new plb(gmbVar, b2));
                    gmbVar.G.setDuration(320L);
                    gmbVar.G.setInterpolator(f73.h);
                    gmbVar.G.start();
                    break;
                }
                break;
            case 3:
                gmbVar.w0 = null;
                gmbVar.U();
                break;
            case 4:
                gmbVar.P(true);
                break;
            case 5:
                gmbVar.W();
                dmb dmbVar = gmbVar.t0;
                ImageReceiver imageReceiver = dmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = dmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                gmbVar.i();
                break;
        }
    }
}
