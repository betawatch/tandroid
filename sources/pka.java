// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pka extends ej9 {
    public final /* synthetic */ qka P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pka(int i, y93 y93Var, qka qkaVar, Context context) {
        super(1, i, y93Var, context, false, true);
        this.P = qkaVar;
    }

    @Override // ej9
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        kub createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, dob.a(this.P.d.r));
    }
}
