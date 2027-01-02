// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lc5 extends hc5 {
    public final /* synthetic */ oc5 h;

    public lc5(oc5 oc5Var) {
        this.h = oc5Var;
        this.e = -1;
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        gc5 gc5Var = new gc5(viewGroup.getContext());
        gc5Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        fc5 fc5Var = new fc5(gc5Var);
        oc5 oc5Var = this.h;
        View view = oc5Var.a1;
        RenderNode renderNode = oc5Var.Y0;
        float f = oc5Var.Z0;
        gc5 gc5Var2 = fc5Var.v;
        gc5Var2.K = view;
        gc5Var2.I = renderNode;
        gc5Var2.J = f;
        gc5Var2.setDelegate(oc5Var.c1);
        return fc5Var;
    }
}
