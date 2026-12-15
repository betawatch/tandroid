// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fc9 extends ag9 {
    public final /* synthetic */ nc9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc9(nc9 nc9Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.g3 = nc9Var;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        nc9 nc9Var = this.g3;
        s97 s97Var = nc9Var.K;
        if (s97Var != null) {
            s97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        nc9Var.f();
    }
}
