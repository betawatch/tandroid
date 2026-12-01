// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class p8a extends u79 {
    public final /* synthetic */ q8a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8a(int i, d73 d73Var, q8a q8aVar, Context context) {
        super(1, i, d73Var, context, false, true);
        this.M = q8aVar;
    }

    @Override // u79
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        nhb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, lbb.a(this.M.d.r));
    }
}
