// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj(Context context, gg2[] gg2VarArr, byte b) {
        super(context);
        this.a = b;
        this.b = gg2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        gg2[] gg2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (gg2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + gg2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 1:
                super.onMeasure(i, i2);
                if (gg2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + gg2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                if (gg2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), gg2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                if (gg2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + gg2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (gg2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + gg2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
