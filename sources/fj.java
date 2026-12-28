// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Context context, ni2[] ni2VarArr, byte b) {
        super(context);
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
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 1:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
