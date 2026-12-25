// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dk extends LinearLayout {
    public boolean a;
    public final /* synthetic */ t58 b;
    public final /* synthetic */ t58 c;
    public final /* synthetic */ t58 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(Context context, t58 t58Var, t58 t58Var2, t58 t58Var3) {
        super(context);
        this.b = t58Var;
        this.c = t58Var2;
        this.d = t58Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = cn.q;
        int i3 = point.x > point.y ? 3 : 5;
        t58 t58Var = this.b;
        t58Var.setItemCount(i3);
        t58 t58Var2 = this.c;
        t58Var2.setItemCount(i3);
        t58 t58Var3 = this.d;
        t58Var3.setItemCount(i3);
        t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
        t58Var2.getLayoutParams().height = cn.M(42.0f) * i3;
        t58Var3.getLayoutParams().height = cn.M(42.0f) * i3;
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
