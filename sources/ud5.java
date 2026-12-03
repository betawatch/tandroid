// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ud5 extends qd5 {
    public final /* synthetic */ xd5 h;

    public ud5(xd5 xd5Var) {
        this.h = xd5Var;
        this.e = -1;
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        pd5 pd5Var = new pd5(viewGroup.getContext());
        pd5Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        od5 od5Var = new od5(pd5Var);
        xd5 xd5Var = this.h;
        View view = xd5Var.X0;
        RenderNode renderNode = xd5Var.V0;
        float f = xd5Var.W0;
        pd5 pd5Var2 = od5Var.v;
        pd5Var2.H = view;
        pd5Var2.F = renderNode;
        pd5Var2.G = f;
        pd5Var2.setDelegate(xd5Var.Z0);
        return od5Var;
    }
}
