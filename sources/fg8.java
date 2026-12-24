// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qob b;

    public /* synthetic */ fg8(qob qobVar, byte b) {
        this.a = b;
        this.b = qobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        qob qobVar = this.b;
        switch (b) {
            case 0:
                qobVar.U();
                break;
            case 1:
                qobVar.d0 = true;
                qobVar.k(true);
                break;
            case 2:
                if (qobVar.G != null) {
                    fob fobVar = qobVar.w;
                    if (fobVar != null) {
                        pp5.c = true;
                        fobVar.setLayerType(2, null);
                    }
                    qobVar.G.addListener(new znb(qobVar, b2));
                    qobVar.G.setDuration(320L);
                    qobVar.G.setInterpolator(a73.h);
                    qobVar.G.start();
                    break;
                }
                break;
            case 3:
                qobVar.w0 = null;
                qobVar.U();
                break;
            case 4:
                qobVar.P(true);
                break;
            case 5:
                qobVar.W();
                nob nobVar = qobVar.t0;
                ImageReceiver imageReceiver = nobVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = nobVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    break;
                }
                break;
            default:
                qobVar.h();
                break;
        }
    }
}
