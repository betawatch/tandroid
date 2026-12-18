// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hi5 extends UndoView {
    public final /* synthetic */ rk5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = rk5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
