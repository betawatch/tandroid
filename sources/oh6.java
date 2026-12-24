// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oh6 extends LimitPreviewView {
    public final /* synthetic */ ph6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh6(ph6 ph6Var, Context context, int i, int i2, int i3, float f, h8c h8cVar) {
        super(context, i, i2, i3, f, h8cVar);
        this.t0 = ph6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
