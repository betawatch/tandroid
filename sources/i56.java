// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k56 b;

    public /* synthetic */ i56(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                an.h3(new a56(k56Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                an.h3(new xe5(k56Var, tL_error, (byte) 24));
                break;
        }
    }
}
