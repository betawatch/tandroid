// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl6 implements q79, te {
    public final /* synthetic */ ul6 a;

    public /* synthetic */ nl6(ul6 ul6Var) {
        this.a = ul6Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        ul6 ul6Var = this.a;
        if ((i < ul6Var.H || i >= ul6Var.I) && (i < ul6Var.L || i >= ul6Var.M)) {
            return false;
        }
        ((tl6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        p8e p8eVar = new p8e();
        ul6 ul6Var = this.a;
        p8eVar.peer = ul6Var.getMessagesController().n1(-ul6Var.n);
        long j = ul6Var.f;
        if (j == ul6Var.getUserConfig().e()) {
            p8eVar.admin_id = ul6Var.getMessagesController().u1(ul6Var.getUserConfig().f());
        } else {
            p8eVar.admin_id = ul6Var.getMessagesController().s1(j);
        }
        ul6Var.g0 = true;
        ul6Var.getConnectionsManager().sendRequest(p8eVar, new kl6(ul6Var, (byte) 0));
    }
}
