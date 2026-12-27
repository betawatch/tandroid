// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ne9 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ qe9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne9(qe9 qe9Var, Activity activity) {
        super(activity);
        this.b = qe9Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qe9 qe9Var = this.b;
        c68 c68Var = qe9Var.L;
        c68 c68Var2 = qe9Var.K;
        this.a = true;
        Point point = an.q;
        int i3 = point.x > point.y ? 3 : 5;
        c68Var2.setItemCount(i3);
        c68Var.setItemCount(i3);
        c68Var2.getLayoutParams().height = an.M(54.0f) * i3;
        c68Var.getLayoutParams().height = an.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        qe9Var.R = size;
        if (size != 0) {
            qe9Var.c(false);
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
