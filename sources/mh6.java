// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mh6 extends LimitPreviewView {
    public final /* synthetic */ nh6 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh6(nh6 nh6Var, Context context, int i, int i2, int i3, float f, z6c z6cVar) {
        super(context, i, i2, i3, f, z6cVar);
        this.t0 = nh6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
