// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class f6a extends m59 {
    public final /* synthetic */ g6a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6a(int i, g63 g63Var, g6a g6aVar, Context context) {
        super(1, i, g63Var, context, false, true);
        this.M = g6aVar;
    }

    @Override // m59
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        cfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, a9b.a(this.M.d.r));
    }
}
