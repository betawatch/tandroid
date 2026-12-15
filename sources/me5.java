// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class me5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ry7 b;
    public final /* synthetic */ ie5 c;
    public final /* synthetic */ je5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me5(LaunchActivity launchActivity, ry7 ry7Var, ie5 ie5Var, je5 je5Var) {
        super(launchActivity);
        this.b = ry7Var;
        this.c = ie5Var;
        this.d = je5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ry7 ry7Var = this.b;
        ry7Var.setItemCount(5);
        ie5 ie5Var = this.c;
        ie5Var.setItemCount(5);
        je5 je5Var = this.d;
        je5Var.setItemCount(5);
        ry7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ie5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        je5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
