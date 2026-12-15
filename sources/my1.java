// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class my1 implements rqc, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.E1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean E1 = chatActivityEnterView.E1(z, i, i2, 0L, true);
                yc7 yc7Var = chatActivityEnterView.M0;
                if (yc7Var != null) {
                    yc7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean E12 = chatActivityEnterView2.E1(z, i, i2, 0L, true);
                yc7 yc7Var2 = chatActivityEnterView2.M0;
                if (yc7Var2 != null) {
                    yc7Var2.f(!E12);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
        }
    }
}
