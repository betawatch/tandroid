// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class jca extends gg9 implements kgb {
    public final /* synthetic */ ada g3;
    public final /* synthetic */ ada h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jca(ada adaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = adaVar;
        this.g3 = adaVar;
    }

    @Override // kgb
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
