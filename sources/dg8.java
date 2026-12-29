// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lmb b;

    public /* synthetic */ dg8(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.U();
                break;
            case 1:
                lmbVar.g0 = true;
                lmbVar.k(true);
                break;
            case 2:
                if (lmbVar.J != null) {
                    amb ambVar = lmbVar.w;
                    if (ambVar != null) {
                        hp5.c = true;
                        ambVar.setLayerType(2, null);
                    }
                    lmbVar.J.addListener(new ulb(lmbVar, b2));
                    lmbVar.J.setDuration(320L);
                    lmbVar.J.setInterpolator(i63.h);
                    lmbVar.J.start();
                    break;
                }
                break;
            case 3:
                lmbVar.z0 = null;
                lmbVar.U();
                break;
            case 4:
                lmbVar.P(true);
                break;
            case 5:
                lmbVar.W();
                imb imbVar = lmbVar.w0;
                ImageReceiver imageReceiver = imbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = imbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    break;
                }
                break;
            default:
                lmbVar.j();
                break;
        }
    }
}
