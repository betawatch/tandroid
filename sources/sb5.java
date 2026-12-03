// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sb5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ fv7 b;
    public final /* synthetic */ ob5 c;
    public final /* synthetic */ pb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb5(LaunchActivity launchActivity, fv7 fv7Var, ob5 ob5Var, pb5 pb5Var) {
        super(launchActivity);
        this.b = fv7Var;
        this.c = ob5Var;
        this.d = pb5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(5);
        ob5 ob5Var = this.c;
        ob5Var.setItemCount(5);
        pb5 pb5Var = this.d;
        pb5Var.setItemCount(5);
        fv7Var.getLayoutParams().height = ol.M(54.0f) * 5;
        ob5Var.getLayoutParams().height = ol.M(54.0f) * 5;
        pb5Var.getLayoutParams().height = ol.M(54.0f) * 5;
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
