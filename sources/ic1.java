// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ic1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgb b;

    public /* synthetic */ ic1(kgb kgbVar, byte b) {
        this.a = b;
        this.b = kgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                kgbVar.n();
                break;
            case 1:
                kgbVar.K0 = false;
                kgbVar.L0 = TLObject.FLAG_31;
                kgbVar.invalidate();
                kgbVar.S0.setVisibility(0);
                kgbVar.T0.setVisibility(0);
                break;
            default:
                ugb ugbVar = kgbVar.S1;
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.P = false;
                    jgbVar.b();
                    jgb jgbVar2 = ugbVar.Y0;
                    jgbVar2.m(0L);
                    nxb nxbVar = jgbVar2.G;
                    if (nxbVar != null) {
                        nxbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
