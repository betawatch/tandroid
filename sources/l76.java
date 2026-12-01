// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l76 extends LimitPreviewView {
    public final /* synthetic */ m76 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l76(m76 m76Var, Context context, int i, int i2, int i3, float f, atb atbVar) {
        super(context, i, i2, i3, f, atbVar);
        this.q0 = m76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
