// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k28 extends df9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ m28 d;

    public k28(m28 m28Var, Context context) {
        this.d = m28Var;
        this.c = context;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        l28 l28Var = (l28) zf9Var.a;
        ViewGroup.LayoutParams layoutParams = l28Var.getLayoutParams();
        m28 m28Var = this.d;
        layoutParams.height = ((m28Var.getHeight() - m28Var.getPaddingTop()) - m28Var.getPaddingBottom()) / 2;
        le8 le8Var = m28Var.j3;
        if (le8Var != null) {
            l28Var.a = le8Var.b(i);
            l28Var.invalidate();
            l28Var.b = m28Var.i3 == i ? 1.0f : 0.0f;
            l28Var.invalidate();
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new l28(this.d, this.c));
    }
}
