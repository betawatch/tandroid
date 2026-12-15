// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bb6 extends LimitPreviewView {
    public final /* synthetic */ cb6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb6(cb6 cb6Var, Context context, int i, int i2, int i3, float f, cyb cybVar) {
        super(context, i, i2, i3, f, cybVar);
        this.q0 = cb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
