// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj(Context context, bh2[] bh2VarArr, byte b) {
        super(context);
        this.a = b;
        this.b = bh2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        bh2[] bh2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 1:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
