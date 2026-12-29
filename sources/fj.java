// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Context context, oi2[] oi2VarArr, byte b) {
        super(context);
        this.a = b;
        this.b = oi2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        oi2[] oi2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 1:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
