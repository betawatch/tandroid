// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qe9 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ te9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe9(te9 te9Var, Activity activity) {
        super(activity);
        this.b = te9Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        te9 te9Var = this.b;
        h68 h68Var = te9Var.L;
        h68 h68Var2 = te9Var.K;
        this.a = true;
        Point point = cn.q;
        int i3 = point.x > point.y ? 3 : 5;
        h68Var2.setItemCount(i3);
        h68Var.setItemCount(i3);
        h68Var2.getLayoutParams().height = cn.M(54.0f) * i3;
        h68Var.getLayoutParams().height = cn.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        te9Var.R = size;
        if (size != 0) {
            te9Var.c(false);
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
