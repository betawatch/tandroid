// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ra8 extends un9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ta8 d;

    public ra8(ta8 ta8Var, Context context) {
        this.d = ta8Var;
        this.c = context;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        sa8 sa8Var = (sa8) qo9Var.a;
        ViewGroup.LayoutParams layoutParams = sa8Var.getLayoutParams();
        ta8 ta8Var = this.d;
        layoutParams.height = ((ta8Var.getHeight() - ta8Var.getPaddingTop()) - ta8Var.getPaddingBottom()) / 2;
        rm8 rm8Var = ta8Var.l3;
        if (rm8Var != null) {
            sa8Var.a = rm8Var.b(i);
            sa8Var.invalidate();
            sa8Var.b = ta8Var.k3 == i ? 1.0f : 0.0f;
            sa8Var.invalidate();
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new sa8(this.d, this.c));
    }
}
