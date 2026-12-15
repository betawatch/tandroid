// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ klb b;

    public /* synthetic */ id1(klb klbVar, byte b) {
        this.a = b;
        this.b = klbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        klb klbVar = this.b;
        switch (b) {
            case 0:
                klbVar.n();
                break;
            case 1:
                klbVar.K0 = false;
                klbVar.L0 = TLObject.FLAG_31;
                klbVar.invalidate();
                klbVar.S0.setVisibility(0);
                klbVar.T0.setVisibility(0);
                break;
            default:
                ulb ulbVar = klbVar.S1;
                jlb jlbVar = ulbVar.Y0;
                if (jlbVar != null) {
                    jlbVar.P = false;
                    jlbVar.b();
                    jlb jlbVar2 = ulbVar.Y0;
                    jlbVar2.m(0L);
                    s2c s2cVar = jlbVar2.G;
                    if (s2cVar != null) {
                        s2cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
