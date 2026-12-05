// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;

    public /* synthetic */ oj1(jk1 jk1Var, byte b) {
        this.a = b;
        this.b = jk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                l11.u(jk1Var.getContext(), ag6.M0(2131748147, null));
                break;
            case 1:
                l11.u(jk1Var.getContext(), ag6.M0(2131748113, null));
                break;
            case 2:
                fhc fhcVar = jk1Var.X0;
                if (fhcVar != null) {
                    boolean z = jk1Var.f0;
                    fhcVar.g3.O((jk1Var.R0 != -1) == jk1Var.a1.a());
                    if (z && jk1Var.R0 != -1) {
                        jk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                jk1Var.k1 = jk1Var.j1;
                break;
            case 4:
                jk1Var.J0.setLoading(false);
                break;
            case 5:
                jk1Var.Y0.setVisibility(8);
                break;
            case 6:
                jk1Var.Y0.setVisibility(8);
                break;
            default:
                int i = jk1Var.o0;
                pl.r(jk1Var.s1);
                if (jk1Var.j1 != jk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = kh7.s1(i).h1(-jk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = jk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new sj1(jk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
