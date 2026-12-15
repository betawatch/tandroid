// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a69 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ d69 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a69(d69 d69Var, Activity activity) {
        super(activity);
        this.b = d69Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        d69 d69Var = this.b;
        ly7 ly7Var = d69Var.I;
        ly7 ly7Var2 = d69Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ly7Var2.setItemCount(i3);
        ly7Var.setItemCount(i3);
        ly7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        ly7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        d69Var.O = size;
        if (size != 0) {
            d69Var.c(false);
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
