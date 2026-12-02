// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class q8a extends v79 {
    public final /* synthetic */ r8a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8a(int i, d73 d73Var, r8a r8aVar, Context context) {
        super(1, i, d73Var, context, false, true);
        this.M = r8aVar;
    }

    @Override // v79
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ohb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, mbb.a(this.M.d.r));
    }
}
