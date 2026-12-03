// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tb5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ fv7 b;
    public final /* synthetic */ pb5 c;
    public final /* synthetic */ qb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb5(LaunchActivity launchActivity, fv7 fv7Var, pb5 pb5Var, qb5 qb5Var) {
        super(launchActivity);
        this.b = fv7Var;
        this.c = pb5Var;
        this.d = qb5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(5);
        pb5 pb5Var = this.c;
        pb5Var.setItemCount(5);
        qb5 qb5Var = this.d;
        qb5Var.setItemCount(5);
        fv7Var.getLayoutParams().height = pl.M(54.0f) * 5;
        pb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
        qb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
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
