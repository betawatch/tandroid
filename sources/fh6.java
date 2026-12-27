// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fh6 extends LimitPreviewView {
    public final /* synthetic */ gh6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh6(gh6 gh6Var, Context context, int i, int i2, int i3, float f, bqd bqdVar) {
        super(context, i, i2, i3, f, bqdVar);
        this.t0 = gh6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
