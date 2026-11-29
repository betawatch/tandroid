// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ij extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ns7 b;
    public final /* synthetic */ ns7 c;
    public final /* synthetic */ ns7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij(Context context, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        super(context);
        this.b = ns7Var;
        this.c = ns7Var2;
        this.d = ns7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = hm.q;
        int i3 = point.x > point.y ? 3 : 5;
        ns7 ns7Var = this.b;
        ns7Var.setItemCount(i3);
        ns7 ns7Var2 = this.c;
        ns7Var2.setItemCount(i3);
        ns7 ns7Var3 = this.d;
        ns7Var3.setItemCount(i3);
        ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
        ns7Var2.getLayoutParams().height = hm.L(42.0f) * i3;
        ns7Var3.getLayoutParams().height = hm.L(42.0f) * i3;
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
