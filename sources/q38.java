// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q38 extends ig9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ s38 d;

    public q38(s38 s38Var, Context context) {
        this.d = s38Var;
        this.c = context;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        r38 r38Var = (r38) eh9Var.a;
        ViewGroup.LayoutParams layoutParams = r38Var.getLayoutParams();
        s38 s38Var = this.d;
        layoutParams.height = ((s38Var.getHeight() - s38Var.getPaddingTop()) - s38Var.getPaddingBottom()) / 2;
        qf8 qf8Var = s38Var.j3;
        if (qf8Var != null) {
            r38Var.a = qf8Var.b(i);
            r38Var.invalidate();
            r38Var.b = s38Var.i3 == i ? 1.0f : 0.0f;
            r38Var.invalidate();
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new nf9(new r38(this.d, this.c));
    }
}
