// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ra1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ uv7 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra1(uue uueVar, Context context, uue uueVar2) {
        super(context, uueVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = uueVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        uv7 uv7Var = this.b1;
        switch (b) {
            case 0:
                za1 za1Var = (za1) uv7Var;
                za1Var.L.j(za1Var.M, i == 0, true);
                break;
            case 1:
                uqa uqaVar = (uqa) uv7Var;
                uqaVar.G0.j(uqaVar.H0, i == 0, true);
                break;
            default:
                uue uueVar = (uue) uv7Var;
                uueVar.Y0.j(uueVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra1(uv7 uv7Var, Context context, e eVar, FrameLayout frameLayout, wie wieVar, byte b) {
        super(context, eVar, frameLayout, false, wieVar);
        this.a1 = b;
        this.b1 = uv7Var;
    }
}
