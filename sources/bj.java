// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ox7 b;
    public final /* synthetic */ ox7 c;
    public final /* synthetic */ ox7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(Context context, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        super(context);
        this.b = ox7Var;
        this.c = ox7Var2;
        this.d = ox7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = am.q;
        int i3 = point.x > point.y ? 3 : 5;
        ox7 ox7Var = this.b;
        ox7Var.setItemCount(i3);
        ox7 ox7Var2 = this.c;
        ox7Var2.setItemCount(i3);
        ox7 ox7Var3 = this.d;
        ox7Var3.setItemCount(i3);
        ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
        ox7Var2.getLayoutParams().height = am.M(42.0f) * i3;
        ox7Var3.getLayoutParams().height = am.M(42.0f) * i3;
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
