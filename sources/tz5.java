// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tz5 extends lc9 {
    public final /* synthetic */ xz5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5(xz5 xz5Var, Context context) {
        super(context, null);
        this.f3 = xz5Var;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
