// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ez8 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ hz8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez8(hz8 hz8Var, Activity activity) {
        super(activity);
        this.b = hz8Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hz8 hz8Var = this.b;
        cs7 cs7Var = hz8Var.I;
        cs7 cs7Var2 = hz8Var.H;
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        cs7Var2.setItemCount(i3);
        cs7Var.setItemCount(i3);
        cs7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        cs7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        hz8Var.O = size;
        if (size != 0) {
            hz8Var.c(false);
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
