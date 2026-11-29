// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ek extends FrameLayout {
    public final /* synthetic */ ai2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(Context context, ai2[] ai2VarArr) {
        super(context);
        this.a = ai2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ai2[] ai2VarArr = this.a;
        if (ai2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
