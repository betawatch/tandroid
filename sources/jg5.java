// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jg5 extends fg5 {
    public final /* synthetic */ mg5 h;

    public jg5(mg5 mg5Var) {
        this.h = mg5Var;
        this.e = -1;
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        eg5 eg5Var = new eg5(viewGroup.getContext());
        eg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        dg5 dg5Var = new dg5(eg5Var);
        mg5 mg5Var = this.h;
        View view = mg5Var.X0;
        RenderNode renderNode = mg5Var.V0;
        float f = mg5Var.W0;
        eg5 eg5Var2 = dg5Var.v;
        eg5Var2.H = view;
        eg5Var2.F = renderNode;
        eg5Var2.G = f;
        eg5Var2.setDelegate(mg5Var.Z0);
        return dg5Var;
    }
}
