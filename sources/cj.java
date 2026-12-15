// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ly7 b;
    public final /* synthetic */ ly7 c;
    public final /* synthetic */ ly7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
        super(context);
        this.b = ly7Var;
        this.c = ly7Var2;
        this.d = ly7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ly7 ly7Var = this.b;
        ly7Var.setItemCount(i3);
        ly7 ly7Var2 = this.c;
        ly7Var2.setItemCount(i3);
        ly7 ly7Var3 = this.d;
        ly7Var3.setItemCount(i3);
        ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        ly7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        ly7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
