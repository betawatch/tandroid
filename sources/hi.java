// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ cs7 b;
    public final /* synthetic */ cs7 c;
    public final /* synthetic */ cs7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(Context context, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
        super(context);
        this.b = cs7Var;
        this.c = cs7Var2;
        this.d = cs7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = gl.q;
        int i3 = point.x > point.y ? 3 : 5;
        cs7 cs7Var = this.b;
        cs7Var.setItemCount(i3);
        cs7 cs7Var2 = this.c;
        cs7Var2.setItemCount(i3);
        cs7 cs7Var3 = this.d;
        cs7Var3.setItemCount(i3);
        cs7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        cs7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        cs7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
