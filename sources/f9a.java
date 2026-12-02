// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class f9a extends n89 {
    public final /* synthetic */ g9a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(int i, w73 w73Var, g9a g9aVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = g9aVar;
    }

    @Override // n89
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        hib createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, fcb.a(this.M.d.r));
    }
}
