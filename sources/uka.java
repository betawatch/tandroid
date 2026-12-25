// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class uka extends un9 implements apb {
    public final /* synthetic */ mla i3;
    public final /* synthetic */ mla j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uka(mla mlaVar, Context context, ab3 ab3Var) {
        super(context, ab3Var);
        this.j3 = mlaVar;
        this.i3 = mlaVar;
    }

    @Override // apb
    public final void b(int[] iArr) {
        iArr[0] = cn.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
