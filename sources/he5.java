// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class he5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ly7 b;
    public final /* synthetic */ de5 c;
    public final /* synthetic */ ee5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he5(LaunchActivity launchActivity, ly7 ly7Var, de5 de5Var, ee5 ee5Var) {
        super(launchActivity);
        this.b = ly7Var;
        this.c = de5Var;
        this.d = ee5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ly7 ly7Var = this.b;
        ly7Var.setItemCount(5);
        de5 de5Var = this.c;
        de5Var.setItemCount(5);
        ee5 ee5Var = this.d;
        ee5Var.setItemCount(5);
        ly7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        de5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ee5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
