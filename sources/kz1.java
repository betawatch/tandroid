// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kz1 implements k1d, ck {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ kz1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.H1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean H1 = chatActivityEnterView.H1(z, i, i2, 0L, true);
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var != null) {
                    ui7Var.f(!H1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean H12 = chatActivityEnterView2.H1(z, i, i2, 0L, true);
                ui7 ui7Var2 = chatActivityEnterView2.P0;
                if (ui7Var2 != null) {
                    ui7Var2.f(!H12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
