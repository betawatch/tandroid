// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n16 extends hf9 {
    public final /* synthetic */ r16 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n16(r16 r16Var, Context context) {
        super(context, null);
        this.g3 = r16Var;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
