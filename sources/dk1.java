// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;

    public /* synthetic */ dk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                e21.u(yk1Var.getContext(), ki6.M0(2131748038, null));
                break;
            case 1:
                e21.u(yk1Var.getContext(), ki6.M0(2131748004, null));
                break;
            case 2:
                t4f t4fVar = yk1Var.a1;
                if (t4fVar != null) {
                    boolean z = yk1Var.i0;
                    t4fVar.j3.O((yk1Var.U0 != -1) == yk1Var.d1.a());
                    if (z && yk1Var.U0 != -1) {
                        yk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                yk1Var.n1 = yk1Var.m1;
                break;
            case 4:
                yk1Var.b1.setVisibility(8);
                break;
            case 5:
                yk1Var.M0.setLoading(false);
                break;
            case 6:
                yk1Var.b1.setVisibility(8);
                break;
            default:
                int i = yk1Var.r0;
                nm.r(yk1Var.v1);
                if (yk1Var.m1 != yk1Var.n1) {
                    jrd jrdVar = new jrd();
                    jrdVar.channel = gj7.w1(i).j1(-yk1Var.s0);
                    jrdVar.restricted = yk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(jrdVar, new hk1(yk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
