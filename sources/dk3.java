// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ xl3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk3(xl3 xl3Var, Context context, xl3 xl3Var2, byte b) {
        super(context, xl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = xl3Var;
                super(context, xl3Var2, false);
                break;
            default:
                this.Y0 = xl3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        xl3 xl3Var = this.Y0;
        switch (b) {
            case 0:
                xl3Var.L1.j(xl3Var.I1, i == 0, true);
                break;
            default:
                xl3Var.L1.j(xl3Var.K1, i == 0, true);
                break;
        }
    }
}
