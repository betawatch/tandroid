// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;

    public /* synthetic */ pi1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                n01.u(kj1Var.getContext(), sc6.M0(2131748150, null));
                break;
            case 1:
                n01.u(kj1Var.getContext(), sc6.M0(2131748116, null));
                break;
            case 2:
                hcc hccVar = kj1Var.X0;
                if (hccVar != null) {
                    boolean z = kj1Var.f0;
                    hccVar.g3.O((kj1Var.R0 != -1) == kj1Var.a1.a());
                    if (z && kj1Var.R0 != -1) {
                        kj1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                kj1Var.k1 = kj1Var.j1;
                break;
            case 4:
                kj1Var.J0.setLoading(false);
                break;
            case 5:
                kj1Var.Y0.setVisibility(8);
                break;
            case 6:
                kj1Var.Y0.setVisibility(8);
                break;
            default:
                int i = kj1Var.o0;
                gl.r(kj1Var.s1);
                if (kj1Var.j1 != kj1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ce7.s1(i).h1(-kj1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = kj1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new ti1(kj1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
