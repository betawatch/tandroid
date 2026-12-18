// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ni extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ni(Activity activity, gk2[] gk2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = gk2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        gk2[] gk2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (gk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (gk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
