// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wjb b;

    public /* synthetic */ fd1(wjb wjbVar, byte b) {
        this.a = b;
        this.b = wjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                wjbVar.n();
                break;
            case 1:
                wjbVar.K0 = false;
                wjbVar.L0 = TLObject.FLAG_31;
                wjbVar.invalidate();
                wjbVar.S0.setVisibility(0);
                wjbVar.T0.setVisibility(0);
                break;
            default:
                gkb gkbVar = wjbVar.S1;
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.P = false;
                    vjbVar.b();
                    vjb vjbVar2 = gkbVar.Y0;
                    vjbVar2.m(0L);
                    y0c y0cVar = vjbVar2.G;
                    if (y0cVar != null) {
                        y0cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
