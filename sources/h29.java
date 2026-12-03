// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h29 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ k29 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h29(k29 k29Var, Activity activity) {
        super(activity);
        this.b = k29Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        k29 k29Var = this.b;
        ev7 ev7Var = k29Var.I;
        ev7 ev7Var2 = k29Var.H;
        this.a = true;
        Point point = ol.q;
        int i3 = point.x > point.y ? 3 : 5;
        ev7Var2.setItemCount(i3);
        ev7Var.setItemCount(i3);
        ev7Var2.getLayoutParams().height = ol.M(54.0f) * i3;
        ev7Var.getLayoutParams().height = ol.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        k29Var.O = size;
        if (size != 0) {
            k29Var.c(false);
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
