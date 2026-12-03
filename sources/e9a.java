// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class e9a extends m89 {
    public final /* synthetic */ f9a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9a(int i, w73 w73Var, f9a f9aVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = f9aVar;
    }

    @Override // m89
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        gib createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ecb.a(this.M.d.r));
    }
}
