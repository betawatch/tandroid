// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eb9 extends ye9 {
    public final /* synthetic */ mb9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb9(mb9 mb9Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.g3 = mb9Var;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        mb9 mb9Var = this.g3;
        x87 x87Var = mb9Var.K;
        if (x87Var != null) {
            x87Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        mb9Var.f();
    }
}
