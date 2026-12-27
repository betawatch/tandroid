// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fj5 extends UndoView {
    public final /* synthetic */ pl5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = pl5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
