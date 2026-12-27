// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dj5 extends UndoView {
    public final /* synthetic */ nl5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = nl5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
