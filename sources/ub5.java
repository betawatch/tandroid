// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ub5 extends qb5 {
    public final /* synthetic */ xb5 h;

    public ub5(xb5 xb5Var) {
        this.h = xb5Var;
        this.e = -1;
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        pb5 pb5Var = new pb5(viewGroup.getContext());
        pb5Var.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
        ob5 ob5Var = new ob5(pb5Var);
        xb5 xb5Var = this.h;
        View view = xb5Var.X0;
        RenderNode renderNode = xb5Var.V0;
        float f = xb5Var.W0;
        pb5 pb5Var2 = ob5Var.v;
        pb5Var2.H = view;
        pb5Var2.F = renderNode;
        pb5Var2.G = f;
        pb5Var2.setDelegate(xb5Var.Z0);
        return ob5Var;
    }
}
