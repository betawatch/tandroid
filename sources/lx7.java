// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lx7 extends aa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nx7 d;

    public lx7(nx7 nx7Var, Context context) {
        this.d = nx7Var;
        this.c = context;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        mx7 mx7Var = (mx7) xa9Var.a;
        ViewGroup.LayoutParams layoutParams = mx7Var.getLayoutParams();
        nx7 nx7Var = this.d;
        layoutParams.height = ((nx7Var.getHeight() - nx7Var.getPaddingTop()) - nx7Var.getPaddingBottom()) / 2;
        j98 j98Var = nx7Var.i3;
        if (j98Var != null) {
            mx7Var.a = j98Var.b(i);
            mx7Var.invalidate();
            mx7Var.b = nx7Var.h3 == i ? 1.0f : 0.0f;
            mx7Var.invalidate();
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new mx7(this.d, this.c));
    }
}
