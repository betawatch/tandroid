// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class id8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ukb b;

    public /* synthetic */ id8(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ukbVar.U();
                break;
            case 1:
                ukbVar.d0 = true;
                ukbVar.k(true);
                break;
            case 2:
                if (ukbVar.G != null) {
                    jkb jkbVar = ukbVar.w;
                    if (jkbVar != null) {
                        eo5.c = true;
                        jkbVar.setLayerType(2, null);
                    }
                    ukbVar.G.addListener(new dkb(ukbVar, b2));
                    ukbVar.G.setDuration(320L);
                    ukbVar.G.setInterpolator(r63.h);
                    ukbVar.G.start();
                    break;
                }
                break;
            case 3:
                ukbVar.w0 = null;
                ukbVar.U();
                break;
            case 4:
                ukbVar.P(true);
                break;
            case 5:
                ukbVar.W();
                rkb rkbVar = ukbVar.t0;
                ImageReceiver imageReceiver = rkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = rkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                ukbVar.h();
                break;
        }
    }
}
