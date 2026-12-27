// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nd9 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ qd9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd9(qd9 qd9Var, Activity activity) {
        super(activity);
        this.b = qd9Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qd9 qd9Var = this.b;
        o58 o58Var = qd9Var.L;
        o58 o58Var2 = qd9Var.K;
        this.a = true;
        Point point = an.q;
        int i3 = point.x > point.y ? 3 : 5;
        o58Var2.setItemCount(i3);
        o58Var.setItemCount(i3);
        o58Var2.getLayoutParams().height = an.M(54.0f) * i3;
        o58Var.getLayoutParams().height = an.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        qd9Var.R = size;
        if (size != 0) {
            qd9Var.c(false);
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
