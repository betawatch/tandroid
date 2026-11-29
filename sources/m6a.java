// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m6a extends t59 {
    public final /* synthetic */ n6a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6a(int i, f73 f73Var, n6a n6aVar, Context context) {
        super(1, i, f73Var, context, false, true);
        this.M = n6aVar;
    }

    @Override // t59
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        lfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, i9b.a(this.M.d.r));
    }
}
