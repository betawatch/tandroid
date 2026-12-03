// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dhb b;

    public /* synthetic */ uc1(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dhb dhbVar = this.b;
        switch (b) {
            case 0:
                dhbVar.n();
                break;
            case 1:
                dhbVar.K0 = false;
                dhbVar.L0 = TLObject.FLAG_31;
                dhbVar.invalidate();
                dhbVar.S0.setVisibility(0);
                dhbVar.T0.setVisibility(0);
                break;
            default:
                nhb nhbVar = dhbVar.S1;
                chb chbVar = nhbVar.Y0;
                if (chbVar != null) {
                    chbVar.P = false;
                    chbVar.b();
                    chb chbVar2 = nhbVar.Y0;
                    chbVar2.m(0L);
                    hyb hybVar = chbVar2.G;
                    if (hybVar != null) {
                        hybVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
