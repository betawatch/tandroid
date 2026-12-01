// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dj extends FrameLayout {
    public final /* synthetic */ vh2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, vh2[] vh2VarArr) {
        super(context);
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
