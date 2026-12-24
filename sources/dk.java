// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dk extends LinearLayout {
    public boolean a;
    public final /* synthetic */ h68 b;
    public final /* synthetic */ h68 c;
    public final /* synthetic */ h68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(Context context, h68 h68Var, h68 h68Var2, h68 h68Var3) {
        super(context);
        this.b = h68Var;
        this.c = h68Var2;
        this.d = h68Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = cn.q;
        int i3 = point.x > point.y ? 3 : 5;
        h68 h68Var = this.b;
        h68Var.setItemCount(i3);
        h68 h68Var2 = this.c;
        h68Var2.setItemCount(i3);
        h68 h68Var3 = this.d;
        h68Var3.setItemCount(i3);
        h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
        h68Var2.getLayoutParams().height = cn.M(42.0f) * i3;
        h68Var3.getLayoutParams().height = cn.M(42.0f) * i3;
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
