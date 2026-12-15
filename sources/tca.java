// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tca extends gc9 {
    public final /* synthetic */ uca M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tca(int i, s83 s83Var, uca ucaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = ucaVar;
    }

    @Override // gc9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        qmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, kgb.a(this.M.d.r));
    }
}
