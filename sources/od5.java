// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class od5 extends UndoView {
    public final /* synthetic */ xf5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = xf5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
