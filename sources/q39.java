// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q39 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ t39 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q39(t39 t39Var, Activity activity) {
        super(activity);
        this.b = t39Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t39 t39Var = this.b;
        pw7 pw7Var = t39Var.I;
        pw7 pw7Var2 = t39Var.H;
        this.a = true;
        Point point = pl.q;
        int i3 = point.x > point.y ? 3 : 5;
        pw7Var2.setItemCount(i3);
        pw7Var.setItemCount(i3);
        pw7Var2.getLayoutParams().height = pl.M(54.0f) * i3;
        pw7Var.getLayoutParams().height = pl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        t39Var.O = size;
        if (size != 0) {
            t39Var.c(false);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
