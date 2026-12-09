// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkb b;

    public /* synthetic */ rd8(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.U();
                break;
            case 1:
                zkbVar.d0 = true;
                zkbVar.k(true);
                break;
            case 2:
                if (zkbVar.G != null) {
                    okb okbVar = zkbVar.w;
                    if (okbVar != null) {
                        fo5.c = true;
                        okbVar.setLayerType(2, null);
                    }
                    zkbVar.G.addListener(new ikb(zkbVar, b2));
                    zkbVar.G.setDuration(320L);
                    zkbVar.G.setInterpolator(t63.h);
                    zkbVar.G.start();
                    break;
                }
                break;
            case 3:
                zkbVar.w0 = null;
                zkbVar.U();
                break;
            case 4:
                zkbVar.P(true);
                break;
            case 5:
                zkbVar.W();
                wkb wkbVar = zkbVar.t0;
                ImageReceiver imageReceiver = wkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = wkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                zkbVar.h();
                break;
        }
    }
}
