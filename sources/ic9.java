// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ic9 extends dg9 {
    public final /* synthetic */ qc9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(qc9 qc9Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.g3 = qc9Var;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        qc9 qc9Var = this.g3;
        v97 v97Var = qc9Var.K;
        if (v97Var != null) {
            v97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        qc9Var.f();
    }
}
