// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k26 extends eg9 {
    public final /* synthetic */ o26 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(o26 o26Var, Context context) {
        super(context, null);
        this.g3 = o26Var;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
