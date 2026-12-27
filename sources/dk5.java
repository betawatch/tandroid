// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dk5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ c68 b;
    public final /* synthetic */ zj5 c;
    public final /* synthetic */ ak5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk5(LaunchActivity launchActivity, c68 c68Var, zj5 zj5Var, ak5 ak5Var) {
        super(launchActivity);
        this.b = c68Var;
        this.c = zj5Var;
        this.d = ak5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        c68 c68Var = this.b;
        c68Var.setItemCount(5);
        zj5 zj5Var = this.c;
        zj5Var.setItemCount(5);
        ak5 ak5Var = this.d;
        ak5Var.setItemCount(5);
        c68Var.getLayoutParams().height = an.M(54.0f) * 5;
        zj5Var.getLayoutParams().height = an.M(54.0f) * 5;
        ak5Var.getLayoutParams().height = an.M(54.0f) * 5;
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
