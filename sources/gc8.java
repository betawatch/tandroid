// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ujb b;

    public /* synthetic */ gc8(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.U();
                break;
            case 1:
                ujbVar.d0 = true;
                ujbVar.k(true);
                break;
            case 2:
                if (ujbVar.G != null) {
                    jjb jjbVar = ujbVar.w;
                    if (jjbVar != null) {
                        vm5.c = true;
                        jjbVar.setLayerType(2, null);
                    }
                    ujbVar.G.addListener(new djb(ujbVar, b2));
                    ujbVar.G.setDuration(320L);
                    ujbVar.G.setInterpolator(j63.h);
                    ujbVar.G.start();
                    break;
                }
                break;
            case 3:
                ujbVar.w0 = null;
                ujbVar.U();
                break;
            case 4:
                ujbVar.P(true);
                break;
            case 5:
                ujbVar.W();
                rjb rjbVar = ujbVar.t0;
                ImageReceiver imageReceiver = rjbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = rjbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                ujbVar.i();
                break;
        }
    }
}
