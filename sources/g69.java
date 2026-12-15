// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g69 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ j69 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g69(j69 j69Var, Activity activity) {
        super(activity);
        this.b = j69Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        j69 j69Var = this.b;
        ry7 ry7Var = j69Var.I;
        ry7 ry7Var2 = j69Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ry7Var2.setItemCount(i3);
        ry7Var.setItemCount(i3);
        ry7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        ry7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        j69Var.O = size;
        if (size != 0) {
            j69Var.c(false);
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
