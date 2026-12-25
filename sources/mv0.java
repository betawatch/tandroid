// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv0 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;

    public /* synthetic */ mv0(vv0 vv0Var, byte b) {
        this.a = b;
        this.b = vv0Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.w0((ArrayList) obj);
                break;
        }
    }
}
