// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ oy7 b;
    public final /* synthetic */ oy7 c;
    public final /* synthetic */ oy7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3) {
        super(context);
        this.b = oy7Var;
        this.c = oy7Var2;
        this.d = oy7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        oy7 oy7Var = this.b;
        oy7Var.setItemCount(i3);
        oy7 oy7Var2 = this.c;
        oy7Var2.setItemCount(i3);
        oy7 oy7Var3 = this.d;
        oy7Var3.setItemCount(i3);
        oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        oy7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        oy7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
        this.a = false;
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
