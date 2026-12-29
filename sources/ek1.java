// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk1 b;

    public /* synthetic */ ek1(zk1 zk1Var, byte b) {
        this.a = b;
        this.b = zk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                f21.u(zk1Var.getContext(), fj6.M0(2131748005, null));
                break;
            case 1:
                f21.u(zk1Var.getContext(), fj6.M0(2131747971, null));
                break;
            case 2:
                l8f l8fVar = zk1Var.a1;
                if (l8fVar != null) {
                    boolean z = zk1Var.i0;
                    l8fVar.j3.O((zk1Var.U0 != -1) == zk1Var.d1.a());
                    if (z && zk1Var.U0 != -1) {
                        zk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                zk1Var.n1 = zk1Var.m1;
                break;
            case 4:
                zk1Var.b1.setVisibility(8);
                break;
            case 5:
                zk1Var.M0.setLoading(false);
                break;
            case 6:
                zk1Var.b1.setVisibility(8);
                break;
            default:
                int i = zk1Var.r0;
                nm.r(zk1Var.v1);
                if (zk1Var.m1 != zk1Var.n1) {
                    eud eudVar = new eud();
                    eudVar.channel = mk7.w1(i).j1(-zk1Var.s0);
                    eudVar.restricted = zk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(eudVar, new ik1(zk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
