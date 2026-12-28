// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ njb b;

    public /* synthetic */ jd1(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                njbVar.n();
                break;
            case 1:
                njbVar.N0 = false;
                njbVar.O0 = TLObject.FLAG_31;
                njbVar.invalidate();
                njbVar.V0.setVisibility(0);
                njbVar.W0.setVisibility(0);
                break;
            default:
                xjb xjbVar = njbVar.V1;
                mjb mjbVar = xjbVar.b1;
                if (mjbVar != null) {
                    mjbVar.S = false;
                    mjbVar.b();
                    mjb mjbVar2 = xjbVar.b1;
                    mjbVar2.m(0L);
                    qne qneVar = mjbVar2.J;
                    if (qneVar != null) {
                        qneVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
