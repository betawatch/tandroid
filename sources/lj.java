// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ py7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(Context context, py7 py7Var, byte b) {
        super(context);
        this.a = b;
        this.c = py7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        py7 py7Var = this.c;
        switch (b) {
            case 0:
                kj kjVar = (kj) py7Var;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                kjVar.setItemCount(i3);
                kjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                qj qjVar = (qj) py7Var;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                qjVar.setItemCount(i3);
                qjVar.getLayoutParams().height = bm.M(42.0f) * i3;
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
