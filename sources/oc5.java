// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oc5 extends UndoView {
    public final /* synthetic */ xe5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = xe5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
