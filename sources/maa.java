// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class maa extends w99 {
    public final /* synthetic */ naa M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public maa(int i, w73 w73Var, naa naaVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = naaVar;
    }

    @Override // w99
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ujb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, udb.a(this.M.d.r));
    }
}
