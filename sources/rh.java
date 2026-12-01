// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rh extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh(Activity activity, vh2[] vh2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = vh2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        vh2[] vh2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (vh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (vh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
