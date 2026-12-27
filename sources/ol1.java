// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm1 b;

    public /* synthetic */ ol1(jm1 jm1Var, byte b) {
        this.a = b;
        this.b = jm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                g31.u(jm1Var.getContext(), qo6.M0(2131748038, null));
                break;
            case 1:
                g31.u(jm1Var.getContext(), qo6.M0(2131748004, null));
                break;
            case 2:
                cee ceeVar = jm1Var.a1;
                if (ceeVar != null) {
                    boolean z = jm1Var.i0;
                    ceeVar.j3.O((jm1Var.U0 != -1) == jm1Var.d1.a());
                    if (z && jm1Var.U0 != -1) {
                        jm1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                jm1Var.n1 = jm1Var.m1;
                break;
            case 4:
                jm1Var.M0.setLoading(false);
                break;
            case 5:
                jm1Var.b1.setVisibility(8);
                break;
            case 6:
                jm1Var.b1.setVisibility(8);
                break;
            default:
                int i = jm1Var.r0;
                an.r(jm1Var.v1);
                if (jm1Var.m1 != jm1Var.n1) {
                    gzc gzcVar = new gzc();
                    gzcVar.channel = kq7.w1(i).j1(-jm1Var.s0);
                    gzcVar.restricted = jm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(gzcVar, new sl1(jm1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
