// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m38 extends fg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ o38 d;

    public m38(o38 o38Var, Context context) {
        this.d = o38Var;
        this.c = context;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        n38 n38Var = (n38) bh9Var.a;
        ViewGroup.LayoutParams layoutParams = n38Var.getLayoutParams();
        o38 o38Var = this.d;
        layoutParams.height = ((o38Var.getHeight() - o38Var.getPaddingTop()) - o38Var.getPaddingBottom()) / 2;
        nf8 nf8Var = o38Var.j3;
        if (nf8Var != null) {
            n38Var.a = nf8Var.b(i);
            n38Var.invalidate();
            n38Var.b = o38Var.i3 == i ? 1.0f : 0.0f;
            n38Var.invalidate();
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new kf9(new n38(this.d, this.c));
    }
}
