// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class a6a extends u99 implements g9b {
    public final /* synthetic */ r6a f3;
    public final /* synthetic */ r6a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6a(r6a r6aVar, Context context, f73 f73Var) {
        super(context, f73Var);
        this.g3 = r6aVar;
        this.f3 = r6aVar;
    }

    @Override // g9b
    public final void b(int[] iArr) {
        iArr[0] = hm.L(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
