// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sab b;

    public /* synthetic */ jab(sab sabVar, byte b) {
        this.a = b;
        this.b = sabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sab sabVar = this.b;
        switch (b) {
            case 0:
                tub tubVar = sabVar.T;
                if (tubVar != null) {
                    sabVar.T = null;
                    sabVar.removeView(tubVar);
                    break;
                }
                break;
            default:
                qab qabVar = sabVar.a0;
                if (qabVar != null) {
                    if (qabVar.r != null) {
                        MediaController.z().d(sabVar.a0.r);
                        ze4.H(sabVar.a).b(sabVar.a0.b, false);
                        sabVar.a0.getClass();
                    }
                    sabVar.a0.a();
                    sabVar.a0 = null;
                }
                sabVar.e0.a();
                sabVar.e0 = null;
                break;
        }
    }
}
