// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ nbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                vvb vvbVar = wbbVar.T;
                if (vvbVar != null) {
                    wbbVar.T = null;
                    wbbVar.removeView(vvbVar);
                    break;
                }
                break;
            default:
                ubb ubbVar = wbbVar.a0;
                if (ubbVar != null) {
                    if (ubbVar.r != null) {
                        MediaController.z().d(wbbVar.a0.r);
                        hf4.H(wbbVar.a).b(wbbVar.a0.b, false);
                        wbbVar.a0.getClass();
                    }
                    wbbVar.a0.a();
                    wbbVar.a0 = null;
                }
                wbbVar.e0.a();
                wbbVar.e0 = null;
                break;
        }
    }
}
