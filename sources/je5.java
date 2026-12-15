// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class je5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ oy7 b;
    public final /* synthetic */ fe5 c;
    public final /* synthetic */ ge5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(LaunchActivity launchActivity, oy7 oy7Var, fe5 fe5Var, ge5 ge5Var) {
        super(launchActivity);
        this.b = oy7Var;
        this.c = fe5Var;
        this.d = ge5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        oy7 oy7Var = this.b;
        oy7Var.setItemCount(5);
        fe5 fe5Var = this.c;
        fe5Var.setItemCount(5);
        ge5 ge5Var = this.d;
        ge5Var.setItemCount(5);
        oy7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        fe5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ge5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
