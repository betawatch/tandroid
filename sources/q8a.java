// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
