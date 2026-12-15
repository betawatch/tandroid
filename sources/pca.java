// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pca extends cc9 {
    public final /* synthetic */ qca M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pca(int i, s83 s83Var, qca qcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = qcaVar;
    }

    @Override // cc9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        gmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ggb.a(this.M.d.r));
    }
}
