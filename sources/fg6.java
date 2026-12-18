// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fg6 extends LimitPreviewView {
    public final /* synthetic */ gg6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg6(gg6 gg6Var, Context context, int i, int i2, int i3, float f, f6c f6cVar) {
        super(context, i, i2, i3, f, f6cVar);
        this.t0 = gg6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
