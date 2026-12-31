// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gx1 implements npf, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.M1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean M1 = chatActivityEnterView.M1(z, i, i2, 0L, true);
                w97 w97Var = chatActivityEnterView.P0;
                if (w97Var != null) {
                    w97Var.f(!M1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean M12 = chatActivityEnterView2.M1(z, i, i2, 0L, true);
                w97 w97Var2 = chatActivityEnterView2.P0;
                if (w97Var2 != null) {
                    w97Var2.f(!M12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
