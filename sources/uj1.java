// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk1 b;

    public /* synthetic */ uj1(pk1 pk1Var, byte b) {
        this.a = b;
        this.b = pk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                q11.u(pk1Var.getContext(), fg6.M0(2131748148, null));
                break;
            case 1:
                q11.u(pk1Var.getContext(), fg6.M0(2131748114, null));
                break;
            case 2:
                mhc mhcVar = pk1Var.X0;
                if (mhcVar != null) {
                    boolean z = pk1Var.f0;
                    mhcVar.h3.O((pk1Var.R0 != -1) == pk1Var.a1.a());
                    if (z && pk1Var.R0 != -1) {
                        pk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                pk1Var.k1 = pk1Var.j1;
                break;
            case 4:
                pk1Var.J0.setLoading(false);
                break;
            case 5:
                pk1Var.Y0.setVisibility(8);
                break;
            case 6:
                pk1Var.Y0.setVisibility(8);
                break;
            default:
                int i = pk1Var.o0;
                ul.r(pk1Var.s1);
                if (pk1Var.j1 != pk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = qh7.s1(i).h1(-pk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = pk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new yj1(pk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
