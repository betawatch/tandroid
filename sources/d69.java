// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d69 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ g69 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d69(g69 g69Var, Activity activity) {
        super(activity);
        this.b = g69Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g69 g69Var = this.b;
        oy7 oy7Var = g69Var.I;
        oy7 oy7Var2 = g69Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        oy7Var2.setItemCount(i3);
        oy7Var.setItemCount(i3);
        oy7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        oy7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        g69Var.O = size;
        if (size != 0) {
            g69Var.c(false);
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
