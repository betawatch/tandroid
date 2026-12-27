// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b02 implements ane, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ b02(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                vj7 vj7Var = chatActivityEnterView.P0;
                if (vj7Var != null) {
                    vj7Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean L12 = chatActivityEnterView2.L1(z, i, i2, 0L, true);
                vj7 vj7Var2 = chatActivityEnterView2.P0;
                if (vj7Var2 != null) {
                    vj7Var2.f(!L12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
