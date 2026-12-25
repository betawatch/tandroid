// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rd9 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ud9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd9(ud9 ud9Var, Activity activity) {
        super(activity);
        this.b = ud9Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ud9 ud9Var = this.b;
        t58 t58Var = ud9Var.L;
        t58 t58Var2 = ud9Var.K;
        this.a = true;
        Point point = cn.q;
        int i3 = point.x > point.y ? 3 : 5;
        t58Var2.setItemCount(i3);
        t58Var.setItemCount(i3);
        t58Var2.getLayoutParams().height = cn.M(54.0f) * i3;
        t58Var.getLayoutParams().height = cn.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        ud9Var.R = size;
        if (size != 0) {
            ud9Var.c(false);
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
