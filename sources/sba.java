// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sba extends kb9 {
    public final /* synthetic */ tba M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sba(int i, g83 g83Var, tba tbaVar, Context context) {
        super(1, i, g83Var, context, false, true);
        this.M = tbaVar;
    }

    @Override // kb9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        zkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, zeb.a(this.M.d.r));
    }
}
