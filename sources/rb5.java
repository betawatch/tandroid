// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rb5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ev7 b;
    public final /* synthetic */ nb5 c;
    public final /* synthetic */ ob5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb5(LaunchActivity launchActivity, ev7 ev7Var, nb5 nb5Var, ob5 ob5Var) {
        super(launchActivity);
        this.b = ev7Var;
        this.c = nb5Var;
        this.d = ob5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ev7 ev7Var = this.b;
        ev7Var.setItemCount(5);
        nb5 nb5Var = this.c;
        nb5Var.setItemCount(5);
        ob5 ob5Var = this.d;
        ob5Var.setItemCount(5);
        ev7Var.getLayoutParams().height = ol.M(54.0f) * 5;
        nb5Var.getLayoutParams().height = ol.M(54.0f) * 5;
        ob5Var.getLayoutParams().height = ol.M(54.0f) * 5;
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
