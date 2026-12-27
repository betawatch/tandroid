// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gm5 extends cm5 {
    public final /* synthetic */ jm5 h;

    public gm5(jm5 jm5Var) {
        this.h = jm5Var;
        this.e = -1;
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        bm5 bm5Var = new bm5(viewGroup.getContext());
        bm5Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        am5 am5Var = new am5(bm5Var);
        jm5 jm5Var = this.h;
        View view = jm5Var.a1;
        RenderNode renderNode = jm5Var.Y0;
        float f = jm5Var.Z0;
        bm5 bm5Var2 = am5Var.v;
        bm5Var2.K = view;
        bm5Var2.I = renderNode;
        bm5Var2.J = f;
        bm5Var2.setDelegate(jm5Var.c1);
        return am5Var;
    }
}
