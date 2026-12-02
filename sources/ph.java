// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ph extends FrameLayout {
    public final /* synthetic */ vh2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph(Activity activity, vh2[] vh2VarArr) {
        super(activity);
        this.a = vh2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vh2[] vh2VarArr = this.a;
        if (vh2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
