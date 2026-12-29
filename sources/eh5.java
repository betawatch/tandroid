// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eh5 extends ah5 {
    public final /* synthetic */ hh5 h;

    public eh5(hh5 hh5Var) {
        this.h = hh5Var;
        this.e = -1;
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        zg5 zg5Var = new zg5(viewGroup.getContext());
        zg5Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        yg5 yg5Var = new yg5(zg5Var);
        hh5 hh5Var = this.h;
        View view = hh5Var.a1;
        RenderNode renderNode = hh5Var.Y0;
        float f = hh5Var.Z0;
        zg5 zg5Var2 = yg5Var.v;
        zg5Var2.K = view;
        zg5Var2.I = renderNode;
        zg5Var2.J = f;
        zg5Var2.setDelegate(hh5Var.c1);
        return yg5Var;
    }
}
