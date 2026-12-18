// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ s48 b;
    public final /* synthetic */ s48 c;
    public final /* synthetic */ s48 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3) {
        super(context);
        this.b = s48Var;
        this.c = s48Var2;
        this.d = s48Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = cm.q;
        int i3 = point.x > point.y ? 3 : 5;
        s48 s48Var = this.b;
        s48Var.setItemCount(i3);
        s48 s48Var2 = this.c;
        s48Var2.setItemCount(i3);
        s48 s48Var3 = this.d;
        s48Var3.setItemCount(i3);
        s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
        s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
        s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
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
