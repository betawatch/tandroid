// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class th extends FrameLayout {
    public final /* synthetic */ vh2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th(Activity activity, vh2[] vh2VarArr) {
        super(activity);
        this.a = vh2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vh2[] vh2VarArr = this.a;
        if (vh2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
