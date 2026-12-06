// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ ux0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                ay0 ay0Var = vx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    qh7.s1(ay0Var.I).Z3((TLRPC.TL_updates) tLObject, false);
                }
                ul.e3(new zw0(ay0Var, (byte) 16));
                break;
            default:
                ul.e3(new xv0(vx0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
