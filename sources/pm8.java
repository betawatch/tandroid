// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewb b;

    public /* synthetic */ pm8(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ewb ewbVar = this.b;
        switch (b) {
            case 0:
                ewbVar.U();
                break;
            case 1:
                ewbVar.g0 = true;
                ewbVar.k(true);
                break;
            case 2:
                if (ewbVar.J != null) {
                    tvb tvbVar = ewbVar.w;
                    if (tvbVar != null) {
                        uu5.c = true;
                        tvbVar.setLayerType(2, null);
                    }
                    ewbVar.J.addListener(new nvb(ewbVar, b2));
                    ewbVar.J.setDuration(320L);
                    ewbVar.J.setInterpolator(d93.h);
                    ewbVar.J.start();
                    break;
                }
                break;
            case 3:
                ewbVar.z0 = null;
                ewbVar.U();
                break;
            case 4:
                ewbVar.P(true);
                break;
            case 5:
                ewbVar.W();
                bwb bwbVar = ewbVar.w0;
                ImageReceiver imageReceiver = bwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = bwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    break;
                }
                break;
            default:
                ewbVar.i();
                break;
        }
    }
}
