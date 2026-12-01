// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q19 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ t19 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q19(t19 t19Var, Activity activity) {
        super(activity);
        this.b = t19Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t19 t19Var = this.b;
        ou7 ou7Var = t19Var.I;
        ou7 ou7Var2 = t19Var.H;
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        ou7Var2.setItemCount(i3);
        ou7Var.setItemCount(i3);
        ou7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        ou7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        t19Var.O = size;
        if (size != 0) {
            t19Var.c(false);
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
