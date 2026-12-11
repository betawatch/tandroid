// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lba extends bb9 {
    public final /* synthetic */ mba M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lba(int i, e83 e83Var, mba mbaVar, Context context) {
        super(1, i, e83Var, context, false, true);
        this.M = mbaVar;
    }

    @Override // bb9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ukb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ueb.a(this.M.d.r));
    }
}
