// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class az5 extends tb9 {
    public final /* synthetic */ ez5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az5(ez5 ez5Var, Context context) {
        super(context, null);
        this.f3 = ez5Var;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
