// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p89 extends lc9 {
    public final /* synthetic */ x89 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p89(x89 x89Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.f3 = x89Var;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        x89 x89Var = this.f3;
        n77 n77Var = x89Var.K;
        if (n77Var != null) {
            n77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        x89Var.f();
    }
}
