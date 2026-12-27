// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class em5 extends am5 {
    public final /* synthetic */ hm5 h;

    public em5(hm5 hm5Var) {
        this.h = hm5Var;
        this.e = -1;
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        zl5 zl5Var = new zl5(viewGroup.getContext());
        zl5Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        yl5 yl5Var = new yl5(zl5Var);
        hm5 hm5Var = this.h;
        View view = hm5Var.a1;
        RenderNode renderNode = hm5Var.Y0;
        float f = hm5Var.Z0;
        zl5 zl5Var2 = yl5Var.v;
        zl5Var2.K = view;
        zl5Var2.I = renderNode;
        zl5Var2.J = f;
        zl5Var2.setDelegate(hm5Var.c1);
        return yl5Var;
    }
}
