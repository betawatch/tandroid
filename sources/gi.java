// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gi extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gi(Activity activity, ni2[] ni2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ni2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ni2[] ni2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ul.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ul.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
