// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn6 implements hb9, te {
    public final /* synthetic */ zn6 a;

    public /* synthetic */ sn6(zn6 zn6Var) {
        this.a = zn6Var;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        zn6 zn6Var = this.a;
        if ((i < zn6Var.H || i >= zn6Var.I) && (i < zn6Var.L || i >= zn6Var.M)) {
            return false;
        }
        ((yn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        k8e k8eVar = new k8e();
        zn6 zn6Var = this.a;
        k8eVar.peer = zn6Var.getMessagesController().n1(-zn6Var.n);
        long j = zn6Var.f;
        if (j == zn6Var.getUserConfig().e()) {
            k8eVar.admin_id = zn6Var.getMessagesController().u1(zn6Var.getUserConfig().f());
        } else {
            k8eVar.admin_id = zn6Var.getMessagesController().s1(j);
        }
        zn6Var.g0 = true;
        zn6Var.getConnectionsManager().sendRequest(k8eVar, new pn6(zn6Var, (byte) 0));
    }
}
