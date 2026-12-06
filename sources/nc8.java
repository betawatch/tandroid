// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkb b;

    public /* synthetic */ nc8(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                dkbVar.U();
                break;
            case 1:
                dkbVar.d0 = true;
                dkbVar.k(true);
                break;
            case 2:
                if (dkbVar.G != null) {
                    sjb sjbVar = dkbVar.w;
                    if (sjbVar != null) {
                        bn5.c = true;
                        sjbVar.setLayerType(2, null);
                    }
                    dkbVar.G.addListener(new mjb(dkbVar, b2));
                    dkbVar.G.setDuration(320L);
                    dkbVar.G.setInterpolator(n63.h);
                    dkbVar.G.start();
                    break;
                }
                break;
            case 3:
                dkbVar.w0 = null;
                dkbVar.U();
                break;
            case 4:
                dkbVar.P(true);
                break;
            case 5:
                dkbVar.W();
                akb akbVar = dkbVar.t0;
                ImageReceiver imageReceiver = akbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = akbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                dkbVar.h();
                break;
        }
    }
}
