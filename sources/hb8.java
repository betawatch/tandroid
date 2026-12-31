// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efb b;

    public /* synthetic */ hb8(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                efbVar.U();
                break;
            case 1:
                efbVar.g0 = true;
                efbVar.k(true);
                break;
            case 2:
                if (efbVar.J != null) {
                    ueb uebVar = efbVar.w;
                    if (uebVar != null) {
                        dm5.c = true;
                        uebVar.setLayerType(2, null);
                    }
                    efbVar.J.addListener(new peb(efbVar, b2));
                    efbVar.J.setDuration(320L);
                    efbVar.J.setInterpolator(t43.h);
                    efbVar.J.start();
                    break;
                }
                break;
            case 3:
                efbVar.z0 = null;
                efbVar.U();
                break;
            case 4:
                efbVar.P(true);
                break;
            case 5:
                efbVar.W();
                bfb bfbVar = efbVar.w0;
                ImageReceiver imageReceiver = bfbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = bfbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    break;
                }
                break;
            default:
                efbVar.i();
                break;
        }
    }
}
