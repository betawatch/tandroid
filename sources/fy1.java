// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fy1 implements rjc, hk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ fy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.H1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean H1 = chatActivityEnterView.H1(z, i, i2, 0L, true);
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var != null) {
                    r87Var.f(!H1);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean H12 = chatActivityEnterView2.H1(z, i, i2, 0L, true);
                r87 r87Var2 = chatActivityEnterView2.M0;
                if (r87Var2 != null) {
                    r87Var2.f(!H12);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
        }
    }
}
