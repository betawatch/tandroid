// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class db5 extends UndoView {
    public final /* synthetic */ nd5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = nd5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
