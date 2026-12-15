// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e69 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ h69 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e69(h69 h69Var, Activity activity) {
        super(activity);
        this.b = h69Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        h69 h69Var = this.b;
        py7 py7Var = h69Var.I;
        py7 py7Var2 = h69Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        py7Var2.setItemCount(i3);
        py7Var.setItemCount(i3);
        py7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        py7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        h69Var.O = size;
        if (size != 0) {
            h69Var.c(false);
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
