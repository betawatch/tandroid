// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ki extends FrameLayout {
    public final /* synthetic */ ri2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(Activity activity, ri2[] ri2VarArr) {
        super(activity);
        this.a = ri2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ri2[] ri2VarArr = this.a;
        if (ri2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
