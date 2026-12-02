// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj1 b;

    public /* synthetic */ bj1(wj1 wj1Var, byte b) {
        this.a = b;
        this.b = wj1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                y01.u(wj1Var.getContext(), ue6.M0(2131748147, null));
                break;
            case 1:
                y01.u(wj1Var.getContext(), ue6.M0(2131748113, null));
                break;
            case 2:
                vec vecVar = wj1Var.X0;
                if (vecVar != null) {
                    boolean z = wj1Var.f0;
                    vecVar.g3.O((wj1Var.R0 != -1) == wj1Var.a1.a());
                    if (z && wj1Var.R0 != -1) {
                        wj1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                wj1Var.k1 = wj1Var.j1;
                break;
            case 4:
                wj1Var.J0.setLoading(false);
                break;
            case 5:
                wj1Var.Y0.setVisibility(8);
                break;
            case 6:
                wj1Var.Y0.setVisibility(8);
                break;
            default:
                int i = wj1Var.o0;
                gl.r(wj1Var.s1);
                if (wj1Var.j1 != wj1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = fg7.s1(i).h1(-wj1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = wj1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new fj1(wj1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
