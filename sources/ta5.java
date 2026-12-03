// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ta5 extends UndoView {
    public final /* synthetic */ dd5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = dd5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
