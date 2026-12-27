// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx6 b;

    public /* synthetic */ sw6(hx6 hx6Var, byte b) {
        this.a = b;
        this.b = hx6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hx6 hx6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new bt6((Object) hx6Var, (Object) tL_error, (byte) 10));
                break;
            default:
                an.h3(new rw6(hx6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
