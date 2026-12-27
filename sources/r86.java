// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r86 extends oo9 {
    public final /* synthetic */ v86 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r86(v86 v86Var, Context context) {
        super(context, null);
        this.i3 = v86Var;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
