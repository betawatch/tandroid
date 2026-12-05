// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bc5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ xb5 c;
    public final /* synthetic */ yb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc5(LaunchActivity launchActivity, pw7 pw7Var, xb5 xb5Var, yb5 yb5Var) {
        super(launchActivity);
        this.b = pw7Var;
        this.c = xb5Var;
        this.d = yb5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        pw7 pw7Var = this.b;
        pw7Var.setItemCount(5);
        xb5 xb5Var = this.c;
        xb5Var.setItemCount(5);
        yb5 yb5Var = this.d;
        yb5Var.setItemCount(5);
        pw7Var.getLayoutParams().height = pl.M(54.0f) * 5;
        xb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
        yb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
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
