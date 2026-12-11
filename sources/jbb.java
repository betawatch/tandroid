// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbb b;

    public /* synthetic */ jbb(sbb sbbVar, byte b) {
        this.a = b;
        this.b = sbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sbb sbbVar = this.b;
        switch (b) {
            case 0:
                rvb rvbVar = sbbVar.T;
                if (rvbVar != null) {
                    sbbVar.T = null;
                    sbbVar.removeView(rvbVar);
                    break;
                }
                break;
            default:
                qbb qbbVar = sbbVar.a0;
                if (qbbVar != null) {
                    if (qbbVar.r != null) {
                        MediaController.y().c(sbbVar.a0.r);
                        gf4.H(sbbVar.a).b(sbbVar.a0.b, false);
                        sbbVar.a0.getClass();
                    }
                    sbbVar.a0.a();
                    sbbVar.a0 = null;
                }
                sbbVar.e0.a();
                sbbVar.e0 = null;
                break;
        }
    }
}
