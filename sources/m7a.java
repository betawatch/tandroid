// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class m7a extends s69 {
    public final /* synthetic */ n7a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7a(int i, j63 j63Var, n7a n7aVar, Context context) {
        super(1, i, j63Var, context, false, true);
        this.M = n7aVar;
    }

    @Override // s69
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        jgb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, hab.a(this.M.d.r));
    }
}
