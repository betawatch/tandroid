// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlb b;

    public /* synthetic */ id1(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                dlbVar.n();
                break;
            case 1:
                dlbVar.K0 = false;
                dlbVar.L0 = TLObject.FLAG_31;
                dlbVar.invalidate();
                dlbVar.S0.setVisibility(0);
                dlbVar.T0.setVisibility(0);
                break;
            default:
                nlb nlbVar = dlbVar.S1;
                clb clbVar = nlbVar.Y0;
                if (clbVar != null) {
                    clbVar.P = false;
                    clbVar.b();
                    clb clbVar2 = nlbVar.Y0;
                    clbVar2.m(0L);
                    k2c k2cVar = clbVar2.G;
                    if (k2cVar != null) {
                        k2cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
