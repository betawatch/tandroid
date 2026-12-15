// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gca extends dg9 implements hgb {
    public final /* synthetic */ xca g3;
    public final /* synthetic */ xca h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gca(xca xcaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = xcaVar;
        this.g3 = xcaVar;
    }

    @Override // hgb
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
