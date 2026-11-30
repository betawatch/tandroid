// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n09 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ q09 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n09(q09 q09Var, Activity activity) {
        super(activity);
        this.b = q09Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q09 q09Var = this.b;
        kt7 kt7Var = q09Var.I;
        kt7 kt7Var2 = q09Var.H;
        this.a = true;
        Point point = hl.q;
        int i3 = point.x > point.y ? 3 : 5;
        kt7Var2.setItemCount(i3);
        kt7Var.setItemCount(i3);
        kt7Var2.getLayoutParams().height = hl.M(54.0f) * i3;
        kt7Var.getLayoutParams().height = hl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        q09Var.O = size;
        if (size != 0) {
            q09Var.c(false);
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
