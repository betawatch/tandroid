// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class li extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(Activity activity, ri2[] ri2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ri2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ri2[] ri2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ri2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), am.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ri2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), am.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
