// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz5 b;

    public /* synthetic */ bz5(dz5 dz5Var, byte b) {
        this.a = b;
        this.b = dz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dz5 dz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mj4(dz5Var, tL_error, tLObject, (byte) 28));
                break;
            default:
                bm.f3(new pj5(dz5Var, tL_error, (byte) 15));
                break;
        }
    }
}
