// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ox7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj(Context context, ox7 ox7Var, byte b) {
        super(context);
        this.a = b;
        this.c = ox7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        ox7 ox7Var = this.c;
        switch (b) {
            case 0:
                jj jjVar = (jj) ox7Var;
                this.b = true;
                Point point = am.q;
                i3 = point.x > point.y ? 3 : 5;
                jjVar.setItemCount(i3);
                jjVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                pj pjVar = (pj) ox7Var;
                this.b = true;
                Point point2 = am.q;
                i3 = point2.x > point2.y ? 3 : 5;
                pjVar.setItemCount(i3);
                pjVar.getLayoutParams().height = am.M(42.0f) * i3;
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
