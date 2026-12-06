// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hc5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ww7 b;
    public final /* synthetic */ dc5 c;
    public final /* synthetic */ ec5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc5(LaunchActivity launchActivity, ww7 ww7Var, dc5 dc5Var, ec5 ec5Var) {
        super(launchActivity);
        this.b = ww7Var;
        this.c = dc5Var;
        this.d = ec5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ww7 ww7Var = this.b;
        ww7Var.setItemCount(5);
        dc5 dc5Var = this.c;
        dc5Var.setItemCount(5);
        ec5 ec5Var = this.d;
        ec5Var.setItemCount(5);
        ww7Var.getLayoutParams().height = ul.M(54.0f) * 5;
        dc5Var.getLayoutParams().height = ul.M(54.0f) * 5;
        ec5Var.getLayoutParams().height = ul.M(54.0f) * 5;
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
