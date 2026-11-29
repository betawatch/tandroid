// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfb b;

    public /* synthetic */ g88(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                lfbVar.U();
                break;
            case 1:
                lfbVar.d0 = true;
                lfbVar.k(true);
                break;
            case 2:
                if (lfbVar.G != null) {
                    afb afbVar = lfbVar.w;
                    if (afbVar != null) {
                        mk5.c = true;
                        afbVar.setLayerType(2, null);
                    }
                    lfbVar.G.addListener(new ueb(lfbVar, b2));
                    lfbVar.G.setDuration(320L);
                    lfbVar.G.setInterpolator(r53.h);
                    lfbVar.G.start();
                    break;
                }
                break;
            case 3:
                lfbVar.w0 = null;
                lfbVar.U();
                break;
            case 4:
                lfbVar.P(true);
                break;
            case 5:
                lfbVar.W();
                ifb ifbVar = lfbVar.t0;
                ImageReceiver imageReceiver = ifbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = ifbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                lfbVar.h();
                break;
        }
    }
}
