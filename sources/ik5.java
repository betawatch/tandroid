// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ik5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ t58 b;
    public final /* synthetic */ ek5 c;
    public final /* synthetic */ fk5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik5(LaunchActivity launchActivity, t58 t58Var, ek5 ek5Var, fk5 fk5Var) {
        super(launchActivity);
        this.b = t58Var;
        this.c = ek5Var;
        this.d = fk5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        t58 t58Var = this.b;
        t58Var.setItemCount(5);
        ek5 ek5Var = this.c;
        ek5Var.setItemCount(5);
        fk5 fk5Var = this.d;
        fk5Var.setItemCount(5);
        t58Var.getLayoutParams().height = cn.M(54.0f) * 5;
        ek5Var.getLayoutParams().height = cn.M(54.0f) * 5;
        fk5Var.getLayoutParams().height = cn.M(54.0f) * 5;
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
