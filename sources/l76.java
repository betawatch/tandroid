// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
