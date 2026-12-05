// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class aaa extends td9 implements sdb {
    public final /* synthetic */ raa f3;
    public final /* synthetic */ raa g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaa(raa raaVar, Context context, w73 w73Var) {
        super(context, w73Var);
        this.g3 = raaVar;
        this.f3 = raaVar;
    }

    @Override // sdb
    public final void b(int[] iArr) {
        iArr[0] = pl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
