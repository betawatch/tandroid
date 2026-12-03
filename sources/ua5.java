// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ua5 extends UndoView {
    public final /* synthetic */ ed5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = ed5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
