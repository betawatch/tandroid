// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class a7a extends ra9 implements fab {
    public final /* synthetic */ r7a f3;
    public final /* synthetic */ r7a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7a(r7a r7aVar, Context context, j63 j63Var) {
        super(context, j63Var);
        this.g3 = r7aVar;
        this.f3 = r7aVar;
    }

    @Override // fab
    public final void b(int[] iArr) {
        iArr[0] = hl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
