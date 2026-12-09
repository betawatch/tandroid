// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class md5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ by7 b;
    public final /* synthetic */ id5 c;
    public final /* synthetic */ jd5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md5(LaunchActivity launchActivity, by7 by7Var, id5 id5Var, jd5 jd5Var) {
        super(launchActivity);
        this.b = by7Var;
        this.c = id5Var;
        this.d = jd5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        by7 by7Var = this.b;
        by7Var.setItemCount(5);
        id5 id5Var = this.c;
        id5Var.setItemCount(5);
        jd5 jd5Var = this.d;
        jd5Var.setItemCount(5);
        by7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        id5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        jd5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
