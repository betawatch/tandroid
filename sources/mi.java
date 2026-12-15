// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mi extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mi(Activity activity, dj2[] dj2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = dj2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        dj2[] dj2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (dj2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + dj2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (dj2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + dj2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
