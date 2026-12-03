// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ev7 b;
    public final /* synthetic */ ev7 c;
    public final /* synthetic */ ev7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(Context context, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
        super(context);
        this.b = ev7Var;
        this.c = ev7Var2;
        this.d = ev7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = ol.q;
        int i3 = point.x > point.y ? 3 : 5;
        ev7 ev7Var = this.b;
        ev7Var.setItemCount(i3);
        ev7 ev7Var2 = this.c;
        ev7Var2.setItemCount(i3);
        ev7 ev7Var3 = this.d;
        ev7Var3.setItemCount(i3);
        ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
        ev7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
        ev7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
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
