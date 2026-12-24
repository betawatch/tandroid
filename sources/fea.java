// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class fea extends bi9 implements eib {
    public final /* synthetic */ wea f3;
    public final /* synthetic */ wea g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fea(wea weaVar, Context context, n83 n83Var) {
        super(context, n83Var);
        this.g3 = weaVar;
        this.f3 = weaVar;
    }

    @Override // eib
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
