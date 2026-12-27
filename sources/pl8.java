// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvb b;

    public /* synthetic */ pl8(gvb gvbVar, byte b) {
        this.a = b;
        this.b = gvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        gvb gvbVar = this.b;
        switch (b) {
            case 0:
                gvbVar.U();
                break;
            case 1:
                gvbVar.g0 = true;
                gvbVar.k(true);
                break;
            case 2:
                if (gvbVar.J != null) {
                    vub vubVar = gvbVar.w;
                    if (vubVar != null) {
                        su5.c = true;
                        vubVar.setLayerType(2, null);
                    }
                    gvbVar.J.addListener(new pub(gvbVar, b2));
                    gvbVar.J.setDuration(320L);
                    gvbVar.J.setInterpolator(c93.h);
                    gvbVar.J.start();
                    break;
                }
                break;
            case 3:
                gvbVar.z0 = null;
                gvbVar.U();
                break;
            case 4:
                gvbVar.P(true);
                break;
            case 5:
                gvbVar.W();
                dvb dvbVar = gvbVar.w0;
                ImageReceiver imageReceiver = dvbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = dvbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    break;
                }
                break;
            default:
                gvbVar.i();
                break;
        }
    }
}
