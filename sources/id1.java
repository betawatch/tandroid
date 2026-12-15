// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ plb b;

    public /* synthetic */ id1(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                plbVar.n();
                break;
            case 1:
                plbVar.K0 = false;
                plbVar.L0 = TLObject.FLAG_31;
                plbVar.invalidate();
                plbVar.S0.setVisibility(0);
                plbVar.T0.setVisibility(0);
                break;
            default:
                zlb zlbVar = plbVar.S1;
                olb olbVar = zlbVar.Y0;
                if (olbVar != null) {
                    olbVar.P = false;
                    olbVar.b();
                    olb olbVar2 = zlbVar.Y0;
                    olbVar2.m(0L);
                    w2c w2cVar = olbVar2.G;
                    if (w2cVar != null) {
                        w2cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
