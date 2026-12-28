// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class db6 extends LimitPreviewView {
    public final /* synthetic */ eb6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db6(eb6 eb6Var, Context context, int i, int i2, int i3, float f, wie wieVar) {
        super(context, i, i2, i3, f, wieVar);
        this.t0 = eb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
