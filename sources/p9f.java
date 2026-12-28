// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p9f implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ wa7 c;

    public p9f(wa7 wa7Var, View view) {
        this.c = wa7Var;
        xxa xxaVar = new xxa((Object) view, (mp4) xxa.p, 0.0f);
        wa7Var.c = xxaVar;
        xxaVar.m.a(1.0f);
        ((xxa) wa7Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = nm.q;
        boolean z = point.x > point.y;
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 == 0 || i6 == i2 || this.b) {
            this.b = false;
            return;
        }
        wa7 wa7Var = this.c;
        ((xxa) wa7Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((xxa) wa7Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((xxa) wa7Var.c).h();
    }
}
