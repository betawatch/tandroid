// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aa5 extends UndoView {
    public final /* synthetic */ jc5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = jc5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
