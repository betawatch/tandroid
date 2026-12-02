// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ga8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ ga8(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.U();
                break;
            case 1:
                ohbVar.d0 = true;
                ohbVar.k(true);
                break;
            case 2:
                if (ohbVar.G != null) {
                    dhb dhbVar = ohbVar.w;
                    if (dhbVar != null) {
                        sl5.c = true;
                        dhbVar.setLayerType(2, null);
                    }
                    ohbVar.G.addListener(new xgb(ohbVar, b2));
                    ohbVar.G.setDuration(320L);
                    ohbVar.G.setInterpolator(q53.h);
                    ohbVar.G.start();
                    break;
                }
                break;
            case 3:
                ohbVar.w0 = null;
                ohbVar.U();
                break;
            case 4:
                ohbVar.P(true);
                break;
            case 5:
                ohbVar.W();
                lhb lhbVar = ohbVar.t0;
                ImageReceiver imageReceiver = lhbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = lhbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                ohbVar.h();
                break;
        }
    }
}
