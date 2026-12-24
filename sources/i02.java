// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i02 implements u3d, cl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ i02(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 1:
                this.b.L1(z, i, 0, 0L, true);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = this.b;
                boolean L1 = chatActivityEnterView.L1(z, i, i2, 0L, true);
                fk7 fk7Var = chatActivityEnterView.P0;
                if (fk7Var != null) {
                    fk7Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                boolean L12 = chatActivityEnterView2.L1(z, i, i2, 0L, true);
                fk7 fk7Var2 = chatActivityEnterView2.P0;
                if (fk7Var2 != null) {
                    fk7Var2.f(!L12);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
        }
    }
}
