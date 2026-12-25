// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kj5 extends UndoView {
    public final /* synthetic */ ul5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = ul5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
