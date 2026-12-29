// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rda extends ld9 {
    public final /* synthetic */ sda P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rda(int i, y73 y73Var, sda sdaVar, Context context) {
        super(1, i, y73Var, context, false, true);
        this.P = sdaVar;
    }

    @Override // ld9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        lmb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, fgb.a(this.P.d.r));
    }
}
