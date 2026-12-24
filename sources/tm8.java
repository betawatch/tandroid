// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lwb b;

    public /* synthetic */ tm8(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        lwb lwbVar = this.b;
        switch (b) {
            case 0:
                lwbVar.U();
                break;
            case 1:
                lwbVar.g0 = true;
                lwbVar.k(true);
                break;
            case 2:
                if (lwbVar.J != null) {
                    awb awbVar = lwbVar.w;
                    if (awbVar != null) {
                        dv5.c = true;
                        awbVar.setLayerType(2, null);
                    }
                    lwbVar.J.addListener(new uvb(lwbVar, b2));
                    lwbVar.J.setDuration(320L);
                    lwbVar.J.setInterpolator(m93.h);
                    lwbVar.J.start();
                    break;
                }
                break;
            case 3:
                lwbVar.z0 = null;
                lwbVar.U();
                break;
            case 4:
                lwbVar.P(true);
                break;
            case 5:
                lwbVar.W();
                iwb iwbVar = lwbVar.w0;
                ImageReceiver imageReceiver = iwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = iwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    break;
                }
                break;
            default:
                lwbVar.i();
                break;
        }
    }
}
