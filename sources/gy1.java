// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gy1 implements hoc, pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ gy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.E1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean E1 = chatActivityEnterView.E1(z, i, i2, 0L, true);
                eb7 eb7Var = chatActivityEnterView.M0;
                if (eb7Var != null) {
                    eb7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean E12 = chatActivityEnterView2.E1(z, i, i2, 0L, true);
                eb7 eb7Var2 = chatActivityEnterView2.M0;
                if (eb7Var2 != null) {
                    eb7Var2.f(!E12);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
        }
    }
}
