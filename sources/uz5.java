// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uz5 extends mc9 {
    public final /* synthetic */ yz5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz5(yz5 yz5Var, Context context) {
        super(context, null);
        this.f3 = yz5Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
