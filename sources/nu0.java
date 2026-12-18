// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu0 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu0 b;

    public /* synthetic */ nu0(xu0 xu0Var, byte b) {
        this.a = b;
        this.b = xu0Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.w0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.v0((ArrayList) obj);
                break;
        }
    }
}
