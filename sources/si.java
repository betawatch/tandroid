// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class si extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ si(Activity activity, ai2[] ai2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ai2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ai2[] ai2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ai2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ai2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
