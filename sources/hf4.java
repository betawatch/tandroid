// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf4 implements te, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg4 b;

    public /* synthetic */ hf4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        fg4 fg4Var = this.b;
        ag4 ag4Var = (ag4) fg4Var.T.get(i);
        if (ag4Var == null || !(view instanceof vhf)) {
            return false;
        }
        vhf vhfVar = (vhf) view;
        fg4Var.J0(ag4Var, vhfVar.getName(), vhfVar.getCurrentObject(), ag4Var.g);
        return true;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.E0();
                break;
            case 1:
            default:
                fg4Var.finishFragment();
                break;
            case 2:
                bf bfVar2 = null;
                if (fg4Var.getParentActivity() != null) {
                    bf bfVar3 = new bf(3, null, fg4Var.getParentActivity());
                    bfVar3.m0 = false;
                    bfVar3.show();
                    bfVar2 = bfVar3;
                }
                lge lgeVar = new lge();
                lgeVar.id = fg4Var.r.a;
                fg4Var.getConnectionsManager().sendRequest(lgeVar, new fx3(fg4Var, bfVar2, (byte) 3));
                break;
            case 3:
                fg4Var.E0();
                break;
        }
    }
}
