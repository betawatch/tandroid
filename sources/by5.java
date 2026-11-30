// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class by5 extends ra9 {
    public final /* synthetic */ fy5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by5(fy5 fy5Var, Context context) {
        super(context, null);
        this.f3 = fy5Var;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.t1) {
            return;
        }
        super.requestLayout();
    }
}
