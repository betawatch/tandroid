// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class le8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkb b;

    public /* synthetic */ le8(qkb qkbVar, byte b) {
        this.a = b;
        this.b = qkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        qkb qkbVar = this.b;
        switch (b) {
            case 0:
                qkbVar.U();
                break;
            case 1:
                qkbVar.g0 = true;
                qkbVar.k(true);
                break;
            case 2:
                if (qkbVar.J != null) {
                    fkb fkbVar = qkbVar.w;
                    if (fkbVar != null) {
                        fp5.c = true;
                        fkbVar.setLayerType(2, null);
                    }
                    qkbVar.J.addListener(new zjb(qkbVar, b2));
                    qkbVar.J.setDuration(320L);
                    qkbVar.J.setInterpolator(h63.h);
                    qkbVar.J.start();
                    break;
                }
                break;
            case 3:
                qkbVar.z0 = null;
                qkbVar.U();
                break;
            case 4:
                qkbVar.P(true);
                break;
            case 5:
                qkbVar.W();
                nkb nkbVar = qkbVar.w0;
                ImageReceiver imageReceiver = nkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = nkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    break;
                }
                break;
            default:
                qkbVar.j();
                break;
        }
    }
}
