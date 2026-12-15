// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hca extends eg9 implements igb {
    public final /* synthetic */ yca g3;
    public final /* synthetic */ yca h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hca(yca ycaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = ycaVar;
        this.g3 = ycaVar;
    }

    @Override // igb
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
