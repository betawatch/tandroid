// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mk5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ h68 b;
    public final /* synthetic */ ik5 c;
    public final /* synthetic */ jk5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk5(LaunchActivity launchActivity, h68 h68Var, ik5 ik5Var, jk5 jk5Var) {
        super(launchActivity);
        this.b = h68Var;
        this.c = ik5Var;
        this.d = jk5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        h68 h68Var = this.b;
        h68Var.setItemCount(5);
        ik5 ik5Var = this.c;
        ik5Var.setItemCount(5);
        jk5 jk5Var = this.d;
        jk5Var.setItemCount(5);
        h68Var.getLayoutParams().height = cn.M(54.0f) * 5;
        ik5Var.getLayoutParams().height = cn.M(54.0f) * 5;
        jk5Var.getLayoutParams().height = cn.M(54.0f) * 5;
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
