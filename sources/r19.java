// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r19 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ u19 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r19(u19 u19Var, Activity activity) {
        super(activity);
        this.b = u19Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        u19 u19Var = this.b;
        pu7 pu7Var = u19Var.I;
        pu7 pu7Var2 = u19Var.H;
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        pu7Var2.setItemCount(i3);
        pu7Var.setItemCount(i3);
        pu7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        pu7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        u19Var.O = size;
        if (size != 0) {
            u19Var.c(false);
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
