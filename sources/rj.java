// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ns7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj(Context context, ns7 ns7Var, byte b) {
        super(context);
        this.a = b;
        this.c = ns7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        ns7 ns7Var = this.c;
        switch (b) {
            case 0:
                qj qjVar = (qj) ns7Var;
                this.b = true;
                Point point = hm.q;
                i3 = point.x > point.y ? 3 : 5;
                qjVar.setItemCount(i3);
                qjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                wj wjVar = (wj) ns7Var;
                this.b = true;
                Point point2 = hm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                wjVar.setItemCount(i3);
                wjVar.getLayoutParams().height = hm.L(42.0f) * i3;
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
