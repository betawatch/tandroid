// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lj extends FrameLayout {
    public final /* synthetic */ ii2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Context context, ii2[] ii2VarArr) {
        super(context);
        this.a = ii2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ii2[] ii2VarArr = this.a;
        if (ii2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), ol.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
