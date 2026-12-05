// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e06 extends td9 {
    public final /* synthetic */ i06 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e06(i06 i06Var, Context context) {
        super(context, null);
        this.f3 = i06Var;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
