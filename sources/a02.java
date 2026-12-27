// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a02 implements lle, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ a02(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.L1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean L1 = chatActivityEnterView.L1(z, i, i2, 0L, true);
                hj7 hj7Var = chatActivityEnterView.P0;
                if (hj7Var != null) {
                    hj7Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean L12 = chatActivityEnterView2.L1(z, i, i2, 0L, true);
                hj7 hj7Var2 = chatActivityEnterView2.P0;
                if (hj7Var2 != null) {
                    hj7Var2.f(!L12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
