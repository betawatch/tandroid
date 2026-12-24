// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class js1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ zv1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(zv1 zv1Var, Context context, zv1 zv1Var2, k0c k0cVar, byte b) {
        super(context, zv1Var2, null, true, k0cVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = zv1Var;
                super(context, zv1Var2, null, false, k0cVar);
                break;
            default:
                this.Y0 = zv1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        zv1 zv1Var = this.Y0;
        switch (b) {
            case 0:
                zv1Var.c1.j(zv1Var.q2, i == 0, true);
                break;
            default:
                zv1Var.c1.j(zv1Var.o2, i == 0, true);
                break;
        }
    }
}
