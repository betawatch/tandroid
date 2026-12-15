// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ id1(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.n();
                break;
            case 1:
                nlbVar.K0 = false;
                nlbVar.L0 = TLObject.FLAG_31;
                nlbVar.invalidate();
                nlbVar.S0.setVisibility(0);
                nlbVar.T0.setVisibility(0);
                break;
            default:
                xlb xlbVar = nlbVar.S1;
                mlb mlbVar = xlbVar.Y0;
                if (mlbVar != null) {
                    mlbVar.P = false;
                    mlbVar.b();
                    mlb mlbVar2 = xlbVar.Y0;
                    mlbVar2.m(0L);
                    u2c u2cVar = mlbVar2.G;
                    if (u2cVar != null) {
                        u2cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
