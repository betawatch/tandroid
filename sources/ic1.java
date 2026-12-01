// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
