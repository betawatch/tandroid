// default package

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du0 b;

    public /* synthetic */ ut0(du0 du0Var, byte b) {
        this.a = b;
        this.b = du0Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (wyb) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.w0((ArrayList) obj);
                break;
        }
    }
}
