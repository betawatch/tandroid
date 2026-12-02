// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class e8a extends ub9 implements kbb {
    public final /* synthetic */ v8a f3;
    public final /* synthetic */ v8a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8a(v8a v8aVar, Context context, d73 d73Var) {
        super(context, d73Var);
        this.g3 = v8aVar;
        this.f3 = v8aVar;
    }

    @Override // kbb
    public final void b(int[] iArr) {
        iArr[0] = gl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
