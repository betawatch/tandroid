// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r86 extends LimitPreviewView {
    public final /* synthetic */ s86 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r86(s86 s86Var, Context context, int i, int i2, int i3, float f, hvb hvbVar) {
        super(context, i, i2, i3, f, hvbVar);
        this.q0 = s86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
