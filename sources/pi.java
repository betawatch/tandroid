// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ fv7 b;
    public final /* synthetic */ fv7 c;
    public final /* synthetic */ fv7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(Context context, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        super(context);
        this.b = fv7Var;
        this.c = fv7Var2;
        this.d = fv7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = ol.q;
        int i3 = point.x > point.y ? 3 : 5;
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(i3);
        fv7 fv7Var2 = this.c;
        fv7Var2.setItemCount(i3);
        fv7 fv7Var3 = this.d;
        fv7Var3.setItemCount(i3);
        fv7Var.getLayoutParams().height = ol.M(42.0f) * i3;
        fv7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
        fv7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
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
