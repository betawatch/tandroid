// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public boolean a;
    public final /* synthetic */ uz7 b;
    public final /* synthetic */ uz7 c;
    public final /* synthetic */ uz7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(Context context, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
        super(context);
        this.b = uz7Var;
        this.c = uz7Var2;
        this.d = uz7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = bm.q;
        int i3 = point.x > point.y ? 3 : 5;
        uz7 uz7Var = this.b;
        uz7Var.setItemCount(i3);
        uz7 uz7Var2 = this.c;
        uz7Var2.setItemCount(i3);
        uz7 uz7Var3 = this.d;
        uz7Var3.setItemCount(i3);
        uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        uz7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        uz7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
