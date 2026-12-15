// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j26 extends dg9 {
    public final /* synthetic */ n26 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(n26 n26Var, Context context) {
        super(context, null);
        this.g3 = n26Var;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
