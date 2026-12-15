// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ml6(vl6 vl6Var, String str, byte b) {
        this.a = b;
        this.b = vl6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vl6 vl6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ol6(vl6Var, tL_error, str, tLObject));
                break;
            default:
                bm.f3(new ol6(vl6Var, tL_error, tLObject, str));
                break;
        }
    }
}
