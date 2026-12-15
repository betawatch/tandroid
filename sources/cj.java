// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ py7 b;
    public final /* synthetic */ py7 c;
    public final /* synthetic */ py7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, py7 py7Var, py7 py7Var2, py7 py7Var3) {
        super(context);
        this.b = py7Var;
        this.c = py7Var2;
        this.d = py7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        py7 py7Var = this.b;
        py7Var.setItemCount(i3);
        py7 py7Var2 = this.c;
        py7Var2.setItemCount(i3);
        py7 py7Var3 = this.d;
        py7Var3.setItemCount(i3);
        py7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        py7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        py7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
