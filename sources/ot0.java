// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot0 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt0 b;

    public /* synthetic */ ot0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.p0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.o0((ArrayList) obj);
                break;
        }
    }
}
