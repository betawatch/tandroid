// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h26 extends ag9 {
    public final /* synthetic */ l26 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h26(l26 l26Var, Context context) {
        super(context, null);
        this.g3 = l26Var;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
