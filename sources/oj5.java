// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oj5 extends UndoView {
    public final /* synthetic */ yl5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = yl5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
