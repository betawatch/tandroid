// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uw1 implements mpf, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ uw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.M1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean M1 = chatActivityEnterView.M1(z, i, i2, 0L, true);
                h77 h77Var = chatActivityEnterView.P0;
                if (h77Var != null) {
                    h77Var.f(!M1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean M12 = chatActivityEnterView2.M1(z, i, i2, 0L, true);
                h77 h77Var2 = chatActivityEnterView2.P0;
                if (h77Var2 != null) {
                    h77Var2.f(!M12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
