// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class md5 extends UndoView {
    public final /* synthetic */ vf5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = vf5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
