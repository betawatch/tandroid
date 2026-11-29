// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nz8 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ qz8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz8(qz8 qz8Var, Activity activity) {
        super(activity);
        this.b = qz8Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qz8 qz8Var = this.b;
        ns7 ns7Var = qz8Var.I;
        ns7 ns7Var2 = qz8Var.H;
        this.a = true;
        Point point = hm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ns7Var2.setItemCount(i3);
        ns7Var.setItemCount(i3);
        ns7Var2.getLayoutParams().height = hm.L(54.0f) * i3;
        ns7Var.getLayoutParams().height = hm.L(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        qz8Var.O = size;
        if (size != 0) {
            qz8Var.c(false);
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
