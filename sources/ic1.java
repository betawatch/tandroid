// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ic1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lgb b;

    public /* synthetic */ ic1(lgb lgbVar, byte b) {
        this.a = b;
        this.b = lgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lgb lgbVar = this.b;
        switch (b) {
            case 0:
                lgbVar.n();
                break;
            case 1:
                lgbVar.K0 = false;
                lgbVar.L0 = TLObject.FLAG_31;
                lgbVar.invalidate();
                lgbVar.S0.setVisibility(0);
                lgbVar.T0.setVisibility(0);
                break;
            default:
                vgb vgbVar = lgbVar.S1;
                kgb kgbVar = vgbVar.Y0;
                if (kgbVar != null) {
                    kgbVar.P = false;
                    kgbVar.b();
                    kgb kgbVar2 = vgbVar.Y0;
                    kgbVar2.m(0L);
                    pxb pxbVar = kgbVar2.G;
                    if (pxbVar != null) {
                        pxbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
