// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ck extends LinearLayout {
    public boolean a;
    public final /* synthetic */ o58 b;
    public final /* synthetic */ o58 c;
    public final /* synthetic */ o58 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(Context context, o58 o58Var, o58 o58Var2, o58 o58Var3) {
        super(context);
        this.b = o58Var;
        this.c = o58Var2;
        this.d = o58Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = an.q;
        int i3 = point.x > point.y ? 3 : 5;
        o58 o58Var = this.b;
        o58Var.setItemCount(i3);
        o58 o58Var2 = this.c;
        o58Var2.setItemCount(i3);
        o58 o58Var3 = this.d;
        o58Var3.setItemCount(i3);
        o58Var.getLayoutParams().height = an.M(42.0f) * i3;
        o58Var2.getLayoutParams().height = an.M(42.0f) * i3;
        o58Var3.getLayoutParams().height = an.M(42.0f) * i3;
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
