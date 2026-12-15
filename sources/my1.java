// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class my1 implements brc, bk {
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
                cd7 cd7Var = chatActivityEnterView.M0;
                if (cd7Var != null) {
                    cd7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean E12 = chatActivityEnterView2.E1(z, i, i2, 0L, true);
                cd7 cd7Var2 = chatActivityEnterView2.M0;
                if (cd7Var2 != null) {
                    cd7Var2.f(!E12);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
        }
    }
}
