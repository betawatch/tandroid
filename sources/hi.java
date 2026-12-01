// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ pu7 b;
    public final /* synthetic */ pu7 c;
    public final /* synthetic */ pu7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(Context context, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        super(context);
        this.b = pu7Var;
        this.c = pu7Var2;
        this.d = pu7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        pu7 pu7Var = this.b;
        pu7Var.setItemCount(i3);
        pu7 pu7Var2 = this.c;
        pu7Var2.setItemCount(i3);
        pu7 pu7Var3 = this.d;
        pu7Var3.setItemCount(i3);
        pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        pu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        pu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
