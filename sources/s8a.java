// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class s8a extends lc9 implements ccb {
    public final /* synthetic */ j9a f3;
    public final /* synthetic */ j9a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8a(j9a j9aVar, Context context, w73 w73Var) {
        super(context, w73Var);
        this.g3 = j9aVar;
        this.f3 = j9aVar;
    }

    @Override // ccb
    public final void b(int[] iArr) {
        iArr[0] = ol.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
