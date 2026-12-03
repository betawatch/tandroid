// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class f9a extends n89 {
    public final /* synthetic */ g9a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(int i, x73 x73Var, g9a g9aVar, Context context) {
        super(1, i, x73Var, context, false, true);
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
