// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fj5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ s48 b;
    public final /* synthetic */ bj5 c;
    public final /* synthetic */ cj5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj5(LaunchActivity launchActivity, s48 s48Var, bj5 bj5Var, cj5 cj5Var) {
        super(launchActivity);
        this.b = s48Var;
        this.c = bj5Var;
        this.d = cj5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        s48 s48Var = this.b;
        s48Var.setItemCount(5);
        bj5 bj5Var = this.c;
        bj5Var.setItemCount(5);
        cj5 cj5Var = this.d;
        cj5Var.setItemCount(5);
        s48Var.getLayoutParams().height = cm.M(54.0f) * 5;
        bj5Var.getLayoutParams().height = cm.M(54.0f) * 5;
        cj5Var.getLayoutParams().height = cm.M(54.0f) * 5;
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
