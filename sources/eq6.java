// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq6 b;

    public /* synthetic */ eq6(tq6 tq6Var, byte b) {
        this.a = b;
        this.b = tq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        tq6 tq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lo6(tq6Var, tL_error, b2));
                break;
            default:
                bm.f3(new dq6(tq6Var, tL_error, tLObject, b2));
                break;
        }
    }
}
