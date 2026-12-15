// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sca extends fc9 {
    public final /* synthetic */ tca M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sca(int i, s83 s83Var, tca tcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = tcaVar;
    }

    @Override // fc9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        nmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, jgb.a(this.M.d.r));
    }
}
