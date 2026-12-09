// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ by7 b;
    public final /* synthetic */ by7 c;
    public final /* synthetic */ by7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, by7 by7Var, by7 by7Var2, by7 by7Var3) {
        super(context);
        this.b = by7Var;
        this.c = by7Var2;
        this.d = by7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        by7 by7Var = this.b;
        by7Var.setItemCount(i3);
        by7 by7Var2 = this.c;
        by7Var2.setItemCount(i3);
        by7 by7Var3 = this.d;
        by7Var3.setItemCount(i3);
        by7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        by7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        by7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
