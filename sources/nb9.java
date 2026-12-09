// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb9 extends hf9 {
    public final /* synthetic */ vb9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb9(vb9 vb9Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.g3 = vb9Var;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vb9 vb9Var = this.g3;
        j97 j97Var = vb9Var.K;
        if (j97Var != null) {
            j97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        vb9Var.f();
    }
}
