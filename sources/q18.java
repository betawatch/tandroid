// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q18 extends ie9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ s18 d;

    public q18(s18 s18Var, Context context) {
        this.d = s18Var;
        this.c = context;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        r18 r18Var = (r18) ef9Var.a;
        ViewGroup.LayoutParams layoutParams = r18Var.getLayoutParams();
        s18 s18Var = this.d;
        layoutParams.height = ((s18Var.getHeight() - s18Var.getPaddingTop()) - s18Var.getPaddingBottom()) / 2;
        pd8 pd8Var = s18Var.j3;
        if (pd8Var != null) {
            r18Var.a = pd8Var.b(i);
            r18Var.invalidate();
            r18Var.b = s18Var.i3 == i ? 1.0f : 0.0f;
            r18Var.invalidate();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new md9(new r18(this.d, this.c));
    }
}
