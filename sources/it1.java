// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class it1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ zw1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(zw1 zw1Var, Context context, zw1 zw1Var2, f6c f6cVar, byte b) {
        super(context, zw1Var2, null, true, f6cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zw1Var;
                super(context, zw1Var2, null, false, f6cVar);
                break;
            default:
                this.b1 = zw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        zw1 zw1Var = this.b1;
        switch (b) {
            case 0:
                zw1Var.e1.j(zw1Var.s2, i == 0, true);
                break;
            default:
                zw1Var.e1.j(zw1Var.q2, i == 0, true);
                break;
        }
    }
}
