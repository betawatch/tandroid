// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ck extends LinearLayout {
    public boolean a;
    public final /* synthetic */ c68 b;
    public final /* synthetic */ c68 c;
    public final /* synthetic */ c68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(Context context, c68 c68Var, c68 c68Var2, c68 c68Var3) {
        super(context);
        this.b = c68Var;
        this.c = c68Var2;
        this.d = c68Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = an.q;
        int i3 = point.x > point.y ? 3 : 5;
        c68 c68Var = this.b;
        c68Var.setItemCount(i3);
        c68 c68Var2 = this.c;
        c68Var2.setItemCount(i3);
        c68 c68Var3 = this.d;
        c68Var3.setItemCount(i3);
        c68Var.getLayoutParams().height = an.M(42.0f) * i3;
        c68Var2.getLayoutParams().height = an.M(42.0f) * i3;
        c68Var3.getLayoutParams().height = an.M(42.0f) * i3;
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
