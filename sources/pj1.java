// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk1 b;

    public /* synthetic */ pj1(kk1 kk1Var, byte b) {
        this.a = b;
        this.b = kk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                l11.u(kk1Var.getContext(), qf6.M0(2131748147, null));
                break;
            case 1:
                l11.u(kk1Var.getContext(), qf6.M0(2131748113, null));
                break;
            case 2:
                qfc qfcVar = kk1Var.X0;
                if (qfcVar != null) {
                    boolean z = kk1Var.f0;
                    qfcVar.g3.O((kk1Var.R0 != -1) == kk1Var.a1.a());
                    if (z && kk1Var.R0 != -1) {
                        kk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                kk1Var.k1 = kk1Var.j1;
                break;
            case 4:
                kk1Var.J0.setLoading(false);
                break;
            case 5:
                kk1Var.Y0.setVisibility(8);
                break;
            case 6:
                kk1Var.Y0.setVisibility(8);
                break;
            default:
                int i = kk1Var.o0;
                pl.r(kk1Var.s1);
                if (kk1Var.j1 != kk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ah7.s1(i).h1(-kk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = kk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new tj1(kk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
