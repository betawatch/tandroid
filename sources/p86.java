// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p86 extends pn9 {
    public final /* synthetic */ t86 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p86(t86 t86Var, Context context) {
        super(context, null);
        this.i3 = t86Var;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
