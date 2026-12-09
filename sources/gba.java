// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gba extends hf9 implements xeb {
    public final /* synthetic */ xba g3;
    public final /* synthetic */ xba h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gba(xba xbaVar, Context context, g83 g83Var) {
        super(context, g83Var);
        this.h3 = xbaVar;
        this.g3 = xbaVar;
    }

    @Override // xeb
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
