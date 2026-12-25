// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nvb b;

    public /* synthetic */ tl8(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                nvbVar.U();
                break;
            case 1:
                nvbVar.g0 = true;
                nvbVar.k(true);
                break;
            case 2:
                if (nvbVar.J != null) {
                    cvb cvbVar = nvbVar.w;
                    if (cvbVar != null) {
                        zu5.c = true;
                        cvbVar.setLayerType(2, null);
                    }
                    nvbVar.J.addListener(new wub(nvbVar, b2));
                    nvbVar.J.setDuration(320L);
                    nvbVar.J.setInterpolator(k93.h);
                    nvbVar.J.start();
                    break;
                }
                break;
            case 3:
                nvbVar.z0 = null;
                nvbVar.U();
                break;
            case 4:
                nvbVar.P(true);
                break;
            case 5:
                nvbVar.W();
                kvb kvbVar = nvbVar.w0;
                ImageReceiver imageReceiver = kvbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = kvbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    break;
                }
                break;
            default:
                nvbVar.i();
                break;
        }
    }
}
