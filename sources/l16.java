// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l16 extends ye9 {
    public final /* synthetic */ p16 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l16(p16 p16Var, Context context) {
        super(context, null);
        this.g3 = p16Var;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
