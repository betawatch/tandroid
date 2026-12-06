// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ns1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ gw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(gw1 gw1Var, Context context, gw1 gw1Var2, nvb nvbVar, byte b) {
        super(context, gw1Var2, null, true, nvbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = gw1Var;
                super(context, gw1Var2, null, false, nvbVar);
                break;
            default:
                this.Y0 = gw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        gw1 gw1Var = this.Y0;
        switch (b) {
            case 0:
                gw1Var.b1.j(gw1Var.p2, i == 0, true);
                break;
            default:
                gw1Var.b1.j(gw1Var.n2, i == 0, true);
                break;
        }
    }
}
