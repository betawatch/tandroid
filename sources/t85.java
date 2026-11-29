// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t85 extends UndoView {
    public final /* synthetic */ db5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = db5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.t2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
