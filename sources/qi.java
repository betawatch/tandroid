// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ pw7 c;
    public final /* synthetic */ pw7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(Context context, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3) {
        super(context);
        this.b = pw7Var;
        this.c = pw7Var2;
        this.d = pw7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = pl.q;
        int i3 = point.x > point.y ? 3 : 5;
        pw7 pw7Var = this.b;
        pw7Var.setItemCount(i3);
        pw7 pw7Var2 = this.c;
        pw7Var2.setItemCount(i3);
        pw7 pw7Var3 = this.d;
        pw7Var3.setItemCount(i3);
        pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
        pw7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
        pw7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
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
