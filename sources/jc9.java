// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jc9 extends eg9 {
    public final /* synthetic */ rc9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc9(rc9 rc9Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.g3 = rc9Var;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        rc9 rc9Var = this.g3;
        w97 w97Var = rc9Var.K;
        if (w97Var != null) {
            w97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        rc9Var.f();
    }
}
