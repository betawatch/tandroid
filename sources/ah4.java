// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah4 implements te, hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh4 b;

    public /* synthetic */ ah4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        yh4 yh4Var = this.b;
        th4 th4Var = (th4) yh4Var.T.get(i);
        if (th4Var == null || !(view instanceof whf)) {
            return false;
        }
        whf whfVar = (whf) view;
        yh4Var.J0(th4Var, whfVar.getName(), whfVar.getCurrentObject(), th4Var.g);
        return true;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                yh4Var.D0();
                break;
            case 1:
            default:
                yh4Var.finishFragment();
                break;
            case 2:
                bf bfVar2 = null;
                if (yh4Var.getParentActivity() != null) {
                    bf bfVar3 = new bf(3, null, yh4Var.getParentActivity());
                    bfVar3.m0 = false;
                    bfVar3.show();
                    bfVar2 = bfVar3;
                }
                dge dgeVar = new dge();
                dgeVar.id = yh4Var.r.a;
                yh4Var.getConnectionsManager().sendRequest(dgeVar, new sy3(yh4Var, bfVar2, (byte) 3));
                break;
            case 3:
                yh4Var.D0();
                break;
        }
    }
}
