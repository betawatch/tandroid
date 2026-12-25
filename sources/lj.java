// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lj extends FrameLayout {
    public final /* synthetic */ hl2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Activity activity, hl2[] hl2VarArr) {
        super(activity);
        this.a = hl2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hl2[] hl2VarArr = this.a;
        if (hl2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
