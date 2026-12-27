// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lk extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ o58 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk(Context context, o58 o58Var, byte b) {
        super(context);
        this.a = b;
        this.c = o58Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        o58 o58Var = this.c;
        switch (b) {
            case 0:
                kk kkVar = (kk) o58Var;
                this.b = true;
                Point point = an.q;
                i3 = point.x > point.y ? 3 : 5;
                kkVar.setItemCount(i3);
                kkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                qk qkVar = (qk) o58Var;
                this.b = true;
                Point point2 = an.q;
                i3 = point2.x > point2.y ? 3 : 5;
                qkVar.setItemCount(i3);
                qkVar.getLayoutParams().height = an.M(42.0f) * i3;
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
