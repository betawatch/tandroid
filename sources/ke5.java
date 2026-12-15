// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ke5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ py7 b;
    public final /* synthetic */ ge5 c;
    public final /* synthetic */ he5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke5(LaunchActivity launchActivity, py7 py7Var, ge5 ge5Var, he5 he5Var) {
        super(launchActivity);
        this.b = py7Var;
        this.c = ge5Var;
        this.d = he5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        py7 py7Var = this.b;
        py7Var.setItemCount(5);
        ge5 ge5Var = this.c;
        ge5Var.setItemCount(5);
        he5 he5Var = this.d;
        he5Var.setItemCount(5);
        py7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ge5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        he5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
