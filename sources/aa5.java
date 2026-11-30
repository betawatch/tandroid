// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aa5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ kt7 b;
    public final /* synthetic */ w95 c;
    public final /* synthetic */ x95 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa5(LaunchActivity launchActivity, kt7 kt7Var, w95 w95Var, x95 x95Var) {
        super(launchActivity);
        this.b = kt7Var;
        this.c = w95Var;
        this.d = x95Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        kt7 kt7Var = this.b;
        kt7Var.setItemCount(5);
        w95 w95Var = this.c;
        w95Var.setItemCount(5);
        x95 x95Var = this.d;
        x95Var.setItemCount(5);
        kt7Var.getLayoutParams().height = hl.M(54.0f) * 5;
        w95Var.getLayoutParams().height = hl.M(54.0f) * 5;
        x95Var.getLayoutParams().height = hl.M(54.0f) * 5;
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
