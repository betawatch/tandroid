// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ txc b;

    public /* synthetic */ pxc(txc txcVar, byte b) {
        this.a = b;
        this.b = txcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                pm1 pm1Var = txcVar.a;
                if (pm1Var.getParent() instanceof View) {
                    ((View) pm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                txcVar.p();
                break;
        }
    }
}
