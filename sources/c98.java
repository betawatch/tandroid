// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;

    public /* synthetic */ c98(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.U();
                break;
            case 1:
                jgbVar.d0 = true;
                jgbVar.k(true);
                break;
            case 2:
                if (jgbVar.G != null) {
                    yfb yfbVar = jgbVar.w;
                    if (yfbVar != null) {
                        vk5.c = true;
                        yfbVar.setLayerType(2, null);
                    }
                    jgbVar.G.addListener(new sfb(jgbVar, b2));
                    jgbVar.G.setDuration(320L);
                    jgbVar.G.setInterpolator(v43.h);
                    jgbVar.G.start();
                    break;
                }
                break;
            case 3:
                jgbVar.w0 = null;
                jgbVar.U();
                break;
            case 4:
                jgbVar.P(true);
                break;
            case 5:
                jgbVar.W();
                ggb ggbVar = jgbVar.t0;
                ImageReceiver imageReceiver = ggbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = ggbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                jgbVar.h();
                break;
        }
    }
}
