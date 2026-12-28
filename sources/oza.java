// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class oza implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ oza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                c3bVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                break;
            case 2:
                yfd yfdVar = (yfd) obj;
                if (yfdVar != null) {
                    c3bVar.s3 = yfdVar.sample_attributes;
                    c3bVar.t3 = yfdVar.prices;
                    c3bVar.u3 = yfdVar.next_prices;
                    c3bVar.e2();
                    break;
                } else {
                    c3bVar.getClass();
                    break;
                }
            default:
                dmc dmcVar = (dmc) obj;
                c3bVar.K2 = false;
                c3bVar.L2 = true;
                if (dmcVar != null) {
                    c3bVar.q3 = Boolean.valueOf(dmcVar.unsaved);
                    xa7 xa7Var = c3bVar.E2;
                    if (xa7Var != null && (message = xa7Var.k) != null) {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof gec) {
                            gec gecVar = (gec) ibcVar;
                            boolean z = gecVar.saved;
                            boolean z2 = !dmcVar.unsaved;
                            if (z != z2) {
                                gecVar.saved = z2;
                            }
                        } else if (ibcVar instanceof cec) {
                            cec cecVar = (cec) ibcVar;
                            boolean z3 = cecVar.saved;
                            boolean z4 = !dmcVar.unsaved;
                            if (z3 != z4) {
                                cecVar.saved = z4;
                            }
                        }
                        c3bVar.l2(xa7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
