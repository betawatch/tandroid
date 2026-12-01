// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ou7 b;
    public final /* synthetic */ ou7 c;
    public final /* synthetic */ ou7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(Context context, ou7 ou7Var, ou7 ou7Var2, ou7 ou7Var3) {
        super(context);
        this.b = ou7Var;
        this.c = ou7Var2;
        this.d = ou7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        ou7 ou7Var = this.b;
        ou7Var.setItemCount(i3);
        ou7 ou7Var2 = this.c;
        ou7Var2.setItemCount(i3);
        ou7 ou7Var3 = this.d;
        ou7Var3.setItemCount(i3);
        ou7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        ou7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        ou7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
