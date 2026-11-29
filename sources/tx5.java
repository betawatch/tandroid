// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tx5 extends u99 {
    public final /* synthetic */ xx5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx5(xx5 xx5Var, Context context) {
        super(context, null);
        this.f3 = xx5Var;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.t1) {
            return;
        }
        super.requestLayout();
    }
}
