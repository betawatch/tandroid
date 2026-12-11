// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aa6 extends LimitPreviewView {
    public final /* synthetic */ ba6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa6(ba6 ba6Var, Context context, int i, int i2, int i3, float f, ewb ewbVar) {
        super(context, i, i2, i3, f, ewbVar);
        this.q0 = ba6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
