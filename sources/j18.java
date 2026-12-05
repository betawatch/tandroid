// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j18 extends yd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ l18 d;

    public j18(l18 l18Var, Context context) {
        this.d = l18Var;
        this.c = context;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        k18 k18Var = (k18) ue9Var.a;
        ViewGroup.LayoutParams layoutParams = k18Var.getLayoutParams();
        l18 l18Var = this.d;
        layoutParams.height = ((l18Var.getHeight() - l18Var.getPaddingTop()) - l18Var.getPaddingBottom()) / 2;
        id8 id8Var = l18Var.i3;
        if (id8Var != null) {
            k18Var.a = id8Var.b(i);
            k18Var.invalidate();
            k18Var.b = l18Var.h3 == i ? 1.0f : 0.0f;
            k18Var.invalidate();
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new dd9(new k18(this.d, this.c));
    }
}
