// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj(Activity activity, al2[] al2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = al2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        al2[] al2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (al2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (al2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
