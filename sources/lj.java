// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
