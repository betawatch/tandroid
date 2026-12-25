// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_restrictSponsoredMessages;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm1 b;

    public /* synthetic */ sl1(nm1 nm1Var, byte b) {
        this.a = b;
        this.b = nm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                k31.u(nm1Var.getContext(), uo6.M0(2131748038, null));
                break;
            case 1:
                k31.u(nm1Var.getContext(), uo6.M0(2131748004, null));
                break;
            case 2:
                ptc ptcVar = nm1Var.a1;
                if (ptcVar != null) {
                    boolean z = nm1Var.i0;
                    ptcVar.j3.O((nm1Var.U0 != -1) == nm1Var.d1.a());
                    if (z && nm1Var.U0 != -1) {
                        nm1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                nm1Var.n1 = nm1Var.m1;
                break;
            case 4:
                nm1Var.M0.setLoading(false);
                break;
            case 5:
                nm1Var.b1.setVisibility(8);
                break;
            case 6:
                nm1Var.b1.setVisibility(8);
                break;
            default:
                int i = nm1Var.r0;
                cn.r(nm1Var.v1);
                if (nm1Var.m1 != nm1Var.n1) {
                    TLMethod_channels_restrictSponsoredMessages tLMethod_channels_restrictSponsoredMessages = new TLMethod_channels_restrictSponsoredMessages();
                    tLMethod_channels_restrictSponsoredMessages.channel = cq7.w1(i).j1(-nm1Var.s0);
                    tLMethod_channels_restrictSponsoredMessages.restricted = nm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_restrictSponsoredMessages, new wl1(nm1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
