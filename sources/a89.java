// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a89 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ d89 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a89(d89 d89Var, Activity activity) {
        super(activity);
        this.b = d89Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        d89 d89Var = this.b;
        uz7 uz7Var = d89Var.I;
        uz7 uz7Var2 = d89Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        uz7Var2.setItemCount(i3);
        uz7Var.setItemCount(i3);
        uz7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        uz7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        d89Var.O = size;
        if (size != 0) {
            d89Var.c(false);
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
