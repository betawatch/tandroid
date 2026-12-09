// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j59 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ m59 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j59(m59 m59Var, Activity activity) {
        super(activity);
        this.b = m59Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        m59 m59Var = this.b;
        by7 by7Var = m59Var.I;
        by7 by7Var2 = m59Var.H;
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        by7Var2.setItemCount(i3);
        by7Var.setItemCount(i3);
        by7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        by7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        m59Var.O = size;
        if (size != 0) {
            m59Var.c(false);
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
