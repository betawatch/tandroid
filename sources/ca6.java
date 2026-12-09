// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ca6 extends LimitPreviewView {
    public final /* synthetic */ da6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca6(da6 da6Var, Context context, int i, int i2, int i3, float f, iwb iwbVar) {
        super(context, i, i2, i3, f, iwbVar);
        this.q0 = da6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
