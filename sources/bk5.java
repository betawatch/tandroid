// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bk5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ o58 b;
    public final /* synthetic */ xj5 c;
    public final /* synthetic */ yj5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk5(LaunchActivity launchActivity, o58 o58Var, xj5 xj5Var, yj5 yj5Var) {
        super(launchActivity);
        this.b = o58Var;
        this.c = xj5Var;
        this.d = yj5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        o58 o58Var = this.b;
        o58Var.setItemCount(5);
        xj5 xj5Var = this.c;
        xj5Var.setItemCount(5);
        yj5 yj5Var = this.d;
        yj5Var.setItemCount(5);
        o58Var.getLayoutParams().height = an.M(54.0f) * 5;
        xj5Var.getLayoutParams().height = an.M(54.0f) * 5;
        yj5Var.getLayoutParams().height = an.M(54.0f) * 5;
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
