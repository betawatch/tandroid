// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class dca extends ag9 implements egb {
    public final /* synthetic */ uca g3;
    public final /* synthetic */ uca h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dca(uca ucaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = ucaVar;
        this.g3 = ucaVar;
    }

    @Override // egb
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
