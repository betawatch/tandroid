// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mj extends FrameLayout {
    public final /* synthetic */ ii2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(Context context, ii2[] ii2VarArr) {
        super(context);
        this.a = ii2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ii2[] ii2VarArr = this.a;
        if (ii2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
