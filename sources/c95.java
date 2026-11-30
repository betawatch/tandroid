// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c95 extends UndoView {
    public final /* synthetic */ lb5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = lb5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.t2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
