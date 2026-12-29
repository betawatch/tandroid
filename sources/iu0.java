// default package

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu0 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru0 b;

    public /* synthetic */ iu0(ru0 ru0Var, byte b) {
        this.a = b;
        this.b = ru0Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (n5c) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.w0((ArrayList) obj);
                break;
        }
    }
}
