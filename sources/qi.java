// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ pu7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi(Context context, pu7 pu7Var, byte b) {
        super(context);
        this.a = b;
        this.c = pu7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        pu7 pu7Var = this.c;
        switch (b) {
            case 0:
                pi piVar = (pi) pu7Var;
                this.b = true;
                Point point = gl.q;
                i3 = point.x > point.y ? 3 : 5;
                piVar.setItemCount(i3);
                piVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                vi viVar = (vi) pu7Var;
                this.b = true;
                Point point2 = gl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                viVar.setItemCount(i3);
                viVar.getLayoutParams().height = gl.M(42.0f) * i3;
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
