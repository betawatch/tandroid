// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lc9 extends gg9 {
    public final /* synthetic */ tc9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc9(tc9 tc9Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.g3 = tc9Var;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        tc9 tc9Var = this.g3;
        y97 y97Var = tc9Var.K;
        if (y97Var != null) {
            y97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        tc9Var.f();
    }
}
