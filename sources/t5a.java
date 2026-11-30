// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class t5a extends l99 implements y8b {
    public final /* synthetic */ k6a f3;
    public final /* synthetic */ k6a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5a(k6a k6aVar, Context context, g63 g63Var) {
        super(context, g63Var);
        this.g3 = k6aVar;
        this.f3 = k6aVar;
    }

    @Override // y8b
    public final void b(int[] iArr) {
        iArr[0] = gl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
