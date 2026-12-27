// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fo3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ zp3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo3(zp3 zp3Var, Context context, zp3 zp3Var2, byte b) {
        super(context, zp3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zp3Var;
                super(context, zp3Var2, false);
                break;
            default:
                this.b1 = zp3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        zp3 zp3Var = this.b1;
        switch (b) {
            case 0:
                zp3Var.O1.j(zp3Var.L1, i == 0, true);
                break;
            default:
                zp3Var.O1.j(zp3Var.N1, i == 0, true);
                break;
        }
    }
}
