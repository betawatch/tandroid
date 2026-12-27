// default package

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv0 b;

    public /* synthetic */ iv0(rv0 rv0Var, byte b) {
        this.a = b;
        this.b = rv0Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (b4c) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.w0((ArrayList) obj);
                break;
        }
    }
}
