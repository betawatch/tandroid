// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldb b;

    public /* synthetic */ cdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                pxb pxbVar = ldbVar.T;
                if (pxbVar != null) {
                    ldbVar.T = null;
                    ldbVar.removeView(pxbVar);
                    break;
                }
                break;
            default:
                jdb jdbVar = ldbVar.a0;
                if (jdbVar != null) {
                    if (jdbVar.r != null) {
                        MediaController.y().c(ldbVar.a0.r);
                        xf4.H(ldbVar.a).b(ldbVar.a0.b, false);
                        ldbVar.a0.getClass();
                    }
                    ldbVar.a0.a();
                    ldbVar.a0 = null;
                }
                ldbVar.e0.a();
                ldbVar.e0 = null;
                break;
        }
    }
}
