// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nxc implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ txc b;

    public /* synthetic */ nxc(txc txcVar, byte b) {
        this.a = b;
        this.b = txcVar;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                txcVar.C = f;
                txcVar.a.invalidate();
                break;
            case 1:
                txcVar.c0 = f;
                pm1 pm1Var = txcVar.a;
                pm1Var.invalidate();
                if (pm1Var.getParent() instanceof View) {
                    ((View) pm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                txcVar.a0 = f;
                pm1 pm1Var2 = txcVar.a;
                pm1Var2.invalidate();
                if (pm1Var2.getParent() instanceof View) {
                    ((View) pm1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
