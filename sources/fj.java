// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ww7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Context context, ww7 ww7Var, byte b) {
        super(context);
        this.a = b;
        this.c = ww7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        ww7 ww7Var = this.c;
        switch (b) {
            case 0:
                ej ejVar = (ej) ww7Var;
                this.b = true;
                Point point = ul.q;
                i3 = point.x > point.y ? 3 : 5;
                ejVar.setItemCount(i3);
                ejVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                kj kjVar = (kj) ww7Var;
                this.b = true;
                Point point2 = ul.q;
                i3 = point2.x > point2.y ? 3 : 5;
                kjVar.setItemCount(i3);
                kjVar.getLayoutParams().height = ul.M(42.0f) * i3;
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
