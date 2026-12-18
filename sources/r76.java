// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r76 extends bn9 {
    public final /* synthetic */ v76 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r76(v76 v76Var, Context context) {
        super(context, null);
        this.j3 = v76Var;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.s1) {
            return;
        }
        super.requestLayout();
    }
}
