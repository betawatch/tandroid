// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj(Activity activity, zk2[] zk2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = zk2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        zk2[] zk2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (zk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + zk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (zk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + zk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
