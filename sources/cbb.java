// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mbb b;

    public /* synthetic */ cbb(mbb mbbVar, byte b) {
        this.a = b;
        this.b = mbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mbb mbbVar = this.b;
        switch (b) {
            case 0:
                jie jieVar = mbbVar.W;
                if (jieVar != null) {
                    mbbVar.W = null;
                    mbbVar.removeView(jieVar);
                    break;
                }
                break;
            default:
                kbb kbbVar = mbbVar.d0;
                if (kbbVar != null) {
                    if (kbbVar.r != null) {
                        MediaController.x().c(mbbVar.d0.r);
                        og4.I(mbbVar.a).b(mbbVar.d0.b, false);
                        mbbVar.d0.getClass();
                    }
                    mbbVar.d0.a();
                    mbbVar.d0 = null;
                }
                mbbVar.h0.a();
                mbbVar.h0 = null;
                break;
        }
    }
}
