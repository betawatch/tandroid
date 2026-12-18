// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ s48 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj(Context context, s48 s48Var, byte b) {
        super(context);
        this.a = b;
        this.c = s48Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        s48 s48Var = this.c;
        switch (b) {
            case 0:
                lj ljVar = (lj) s48Var;
                this.b = true;
                Point point = cm.q;
                i3 = point.x > point.y ? 3 : 5;
                ljVar.setItemCount(i3);
                ljVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                rj rjVar = (rj) s48Var;
                this.b = true;
                Point point2 = cm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                rjVar.setItemCount(i3);
                rjVar.getLayoutParams().height = cm.M(42.0f) * i3;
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
