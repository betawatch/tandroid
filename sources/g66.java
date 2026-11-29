// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g66 extends LimitPreviewView {
    public final /* synthetic */ h66 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g66(h66 h66Var, Context context, int i, int i2, int i3, float f, wqb wqbVar) {
        super(context, i, i2, i3, f, wqbVar);
        this.q0 = h66Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
