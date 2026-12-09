// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class clb extends hj6 {
    public final /* synthetic */ dlb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clb(dlb dlbVar, Context context, float f) {
        super(context, f);
        this.S = dlbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
