// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hh6 extends LimitPreviewView {
    public final /* synthetic */ ih6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh6(ih6 ih6Var, Context context, int i, int i2, int i3, float f, krd krdVar) {
        super(context, i, i2, i3, f, krdVar);
        this.t0 = ih6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
