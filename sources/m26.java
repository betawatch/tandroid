// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m26 extends gg9 {
    public final /* synthetic */ q26 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m26(q26 q26Var, Context context) {
        super(context, null);
        this.g3 = q26Var;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
