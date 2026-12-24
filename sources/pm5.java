// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pm5 extends lm5 {
    public final /* synthetic */ sm5 h;

    public pm5(sm5 sm5Var) {
        this.h = sm5Var;
        this.e = -1;
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        km5 km5Var = new km5(viewGroup.getContext());
        km5Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        jm5 jm5Var = new jm5(km5Var);
        sm5 sm5Var = this.h;
        View view = sm5Var.a1;
        RenderNode renderNode = sm5Var.Y0;
        float f = sm5Var.Z0;
        km5 km5Var2 = jm5Var.v;
        km5Var2.K = view;
        km5Var2.I = renderNode;
        km5Var2.J = f;
        km5Var2.setDelegate(sm5Var.c1);
        return jm5Var;
    }
}
