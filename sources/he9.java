// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class he9 extends bi9 {
    public final /* synthetic */ pe9 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he9(pe9 pe9Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.f3 = pe9Var;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        pe9 pe9Var = this.f3;
        ab7 ab7Var = pe9Var.K;
        if (ab7Var != null) {
            ab7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pe9Var.f();
    }
}
