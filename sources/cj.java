// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ry7 b;
    public final /* synthetic */ ry7 c;
    public final /* synthetic */ ry7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3) {
        super(context);
        this.b = ry7Var;
        this.c = ry7Var2;
        this.d = ry7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ry7 ry7Var = this.b;
        ry7Var.setItemCount(i3);
        ry7 ry7Var2 = this.c;
        ry7Var2.setItemCount(i3);
        ry7 ry7Var3 = this.d;
        ry7Var3.setItemCount(i3);
        ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        ry7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        ry7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
