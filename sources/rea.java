// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rea extends ee9 {
    public final /* synthetic */ sea M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rea(int i, n83 n83Var, sea seaVar, Context context) {
        super(1, i, n83Var, context, false, true);
        this.M = seaVar;
    }

    @Override // ee9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        qob createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, gib.a(this.M.d.r));
    }
}
