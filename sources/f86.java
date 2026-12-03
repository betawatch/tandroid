// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f86 extends LimitPreviewView {
    public final /* synthetic */ g86 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f86(g86 g86Var, Context context, int i, int i2, int i3, float f, rtb rtbVar) {
        super(context, i, i2, i3, f, rtbVar);
        this.q0 = g86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
