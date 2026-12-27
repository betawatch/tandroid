// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rb8 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tb8 d;

    public rb8(tb8 tb8Var, Context context) {
        this.d = tb8Var;
        this.c = context;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        sb8 sb8Var = (sb8) pp9Var.a;
        ViewGroup.LayoutParams layoutParams = sb8Var.getLayoutParams();
        tb8 tb8Var = this.d;
        layoutParams.height = ((tb8Var.getHeight() - tb8Var.getPaddingTop()) - tb8Var.getPaddingBottom()) / 2;
        rn8 rn8Var = tb8Var.l3;
        if (rn8Var != null) {
            sb8Var.a = rn8Var.b(i);
            sb8Var.invalidate();
            sb8Var.b = tb8Var.k3 == i ? 1.0f : 0.0f;
            sb8Var.invalidate();
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(new sb8(this.d, this.c));
    }
}
