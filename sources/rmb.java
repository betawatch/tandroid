// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bnb b;

    public /* synthetic */ rmb(bnb bnbVar, byte b) {
        this.a = b;
        this.b = bnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bnb bnbVar = this.b;
        switch (b) {
            case 0:
                t7c t7cVar = bnbVar.W;
                if (t7cVar != null) {
                    bnbVar.W = null;
                    bnbVar.removeView(t7cVar);
                    break;
                }
                break;
            default:
                zmb zmbVar = bnbVar.d0;
                if (zmbVar != null) {
                    if (zmbVar.r != null) {
                        MediaController.x().c(bnbVar.d0.r);
                        ok4.I(bnbVar.a).b(bnbVar.d0.b, false);
                        bnbVar.d0.getClass();
                    }
                    bnbVar.d0.a();
                    bnbVar.d0 = null;
                }
                bnbVar.h0.a();
                bnbVar.h0 = null;
                break;
        }
    }
}
