// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ ni4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new x24(kj4Var, tLObject, (byte) 28));
                break;
            default:
                kj4Var.getClass();
                bm.f3(new g33(kj4Var, tL_error, tLObject, (byte) 27));
                break;
        }
    }
}
