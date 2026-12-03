// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i29 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ l29 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i29(l29 l29Var, Activity activity) {
        super(activity);
        this.b = l29Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        l29 l29Var = this.b;
        fv7 fv7Var = l29Var.I;
        fv7 fv7Var2 = l29Var.H;
        this.a = true;
        Point point = ol.q;
        int i3 = point.x > point.y ? 3 : 5;
        fv7Var2.setItemCount(i3);
        fv7Var.setItemCount(i3);
        fv7Var2.getLayoutParams().height = ol.M(54.0f) * i3;
        fv7Var.getLayoutParams().height = ol.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        l29Var.O = size;
        if (size != 0) {
            l29Var.c(false);
        }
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
