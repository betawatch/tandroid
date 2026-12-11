// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ tp4 c;

    public gp4(tp4 tp4Var) {
        this.c = tp4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        tp4 tp4Var = this.c;
        rp4 rp4Var = tp4Var.b;
        if (!rp4Var.e() || rect.equals(rect2)) {
            return;
        }
        tp4Var.h = true;
        if (rp4Var.e()) {
            tp4Var.c();
        }
    }
}
