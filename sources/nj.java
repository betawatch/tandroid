// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj(Activity activity, hl2[] hl2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = hl2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        hl2[] hl2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (hl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (hl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
