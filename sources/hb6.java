// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hb6 extends LimitPreviewView {
    public final /* synthetic */ ib6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb6(ib6 ib6Var, Context context, int i, int i2, int i3, float f, ule uleVar) {
        super(context, i, i2, i3, f, uleVar);
        this.t0 = ib6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
