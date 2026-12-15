// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ld5 extends UndoView {
    public final /* synthetic */ uf5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = uf5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
