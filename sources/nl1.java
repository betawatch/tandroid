// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;

    public /* synthetic */ nl1(im1 im1Var, byte b) {
        this.a = b;
        this.b = im1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                f31.u(im1Var.getContext(), oo6.M0(2131748038, null));
                break;
            case 1:
                f31.u(im1Var.getContext(), oo6.M0(2131748004, null));
                break;
            case 2:
                qce qceVar = im1Var.a1;
                if (qceVar != null) {
                    boolean z = im1Var.i0;
                    qceVar.j3.O((im1Var.U0 != -1) == im1Var.d1.a());
                    if (z && im1Var.U0 != -1) {
                        im1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                im1Var.n1 = im1Var.m1;
                break;
            case 4:
                im1Var.M0.setLoading(false);
                break;
            case 5:
                im1Var.b1.setVisibility(8);
                break;
            case 6:
                im1Var.b1.setVisibility(8);
                break;
            default:
                int i = im1Var.r0;
                an.r(im1Var.v1);
                if (im1Var.m1 != im1Var.n1) {
                    yxc yxcVar = new yxc();
                    yxcVar.channel = wp7.w1(i).j1(-im1Var.s0);
                    yxcVar.restricted = im1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(yxcVar, new rl1(im1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
