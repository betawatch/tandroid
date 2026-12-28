// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ wy7 c;
    public final /* synthetic */ wy7 d;
    public final /* synthetic */ wy7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj(Context context, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        wy7 wy7Var = this.c;
        wy7 wy7Var2 = this.d;
        wy7 wy7Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = nm.q;
                i3 = point.x > point.y ? 3 : 5;
                wy7Var.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                wy7Var.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }
}
