// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
