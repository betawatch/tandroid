// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mk extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ h68 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk(Context context, h68 h68Var, byte b) {
        super(context);
        this.a = b;
        this.c = h68Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        h68 h68Var = this.c;
        switch (b) {
            case 0:
                lk lkVar = (lk) h68Var;
                this.b = true;
                Point point = cn.q;
                i3 = point.x > point.y ? 3 : 5;
                lkVar.setItemCount(i3);
                lkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                rk rkVar = (rk) h68Var;
                this.b = true;
                Point point2 = cn.q;
                i3 = point2.x > point2.y ? 3 : 5;
                rkVar.setItemCount(i3);
                rkVar.getLayoutParams().height = cn.M(42.0f) * i3;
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
