// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r95 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ns7 b;
    public final /* synthetic */ n95 c;
    public final /* synthetic */ o95 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r95(LaunchActivity launchActivity, ns7 ns7Var, n95 n95Var, o95 o95Var) {
        super(launchActivity);
        this.b = ns7Var;
        this.c = n95Var;
        this.d = o95Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ns7 ns7Var = this.b;
        ns7Var.setItemCount(5);
        n95 n95Var = this.c;
        n95Var.setItemCount(5);
        o95 o95Var = this.d;
        o95Var.setItemCount(5);
        ns7Var.getLayoutParams().height = hm.L(54.0f) * 5;
        n95Var.getLayoutParams().height = hm.L(54.0f) * 5;
        o95Var.getLayoutParams().height = hm.L(54.0f) * 5;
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
