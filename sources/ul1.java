// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_restrictSponsoredMessages;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm1 b;

    public /* synthetic */ ul1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                m31.u(pm1Var.getContext(), xo6.M0(2131748035, null));
                break;
            case 1:
                m31.u(pm1Var.getContext(), xo6.M0(2131748001, null));
                break;
            case 2:
                yuc yucVar = pm1Var.a1;
                if (yucVar != null) {
                    boolean z = pm1Var.i0;
                    yucVar.j3.O((pm1Var.U0 != -1) == pm1Var.d1.a());
                    if (z && pm1Var.U0 != -1) {
                        pm1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                pm1Var.n1 = pm1Var.m1;
                break;
            case 4:
                pm1Var.M0.setLoading(false);
                break;
            case 5:
                pm1Var.b1.setVisibility(8);
                break;
            case 6:
                pm1Var.b1.setVisibility(8);
                break;
            default:
                int i = pm1Var.r0;
                cn.r(pm1Var.v1);
                if (pm1Var.m1 != pm1Var.n1) {
                    TLMethod_channels_restrictSponsoredMessages tLMethod_channels_restrictSponsoredMessages = new TLMethod_channels_restrictSponsoredMessages();
                    tLMethod_channels_restrictSponsoredMessages.channel = pq7.v1(i).i1(-pm1Var.s0);
                    tLMethod_channels_restrictSponsoredMessages.restricted = pm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_restrictSponsoredMessages, new yl1(pm1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
