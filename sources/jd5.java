// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jd5 extends UndoView {
    public final /* synthetic */ sf5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = sf5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
