// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ii extends LinearLayout {
    public boolean a;
    public final /* synthetic */ kt7 b;
    public final /* synthetic */ kt7 c;
    public final /* synthetic */ kt7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(Context context, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
        super(context);
        this.b = kt7Var;
        this.c = kt7Var2;
        this.d = kt7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = hl.q;
        int i3 = point.x > point.y ? 3 : 5;
        kt7 kt7Var = this.b;
        kt7Var.setItemCount(i3);
        kt7 kt7Var2 = this.c;
        kt7Var2.setItemCount(i3);
        kt7 kt7Var3 = this.d;
        kt7Var3.setItemCount(i3);
        kt7Var.getLayoutParams().height = hl.M(42.0f) * i3;
        kt7Var2.getLayoutParams().height = hl.M(42.0f) * i3;
        kt7Var3.getLayoutParams().height = hl.M(42.0f) * i3;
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
