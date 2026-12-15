// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t38 extends lg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v38 d;

    public t38(v38 v38Var, Context context) {
        this.d = v38Var;
        this.c = context;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        u38 u38Var = (u38) hh9Var.a;
        ViewGroup.LayoutParams layoutParams = u38Var.getLayoutParams();
        v38 v38Var = this.d;
        layoutParams.height = ((v38Var.getHeight() - v38Var.getPaddingTop()) - v38Var.getPaddingBottom()) / 2;
        tf8 tf8Var = v38Var.j3;
        if (tf8Var != null) {
            u38Var.a = tf8Var.b(i);
            u38Var.invalidate();
            u38Var.b = v38Var.i3 == i ? 1.0f : 0.0f;
            u38Var.invalidate();
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new qf9(new u38(this.d, this.c));
    }
}
