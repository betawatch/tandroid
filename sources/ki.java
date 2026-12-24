// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ki extends FrameLayout {
    public final /* synthetic */ dj2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(Activity activity, dj2[] dj2VarArr) {
        super(activity);
        this.a = dj2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dj2[] dj2VarArr = this.a;
        if (dj2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + dj2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
