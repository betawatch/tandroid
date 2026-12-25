// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hla extends yj9 {
    public final /* synthetic */ ila P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hla(int i, ab3 ab3Var, ila ilaVar, Context context) {
        super(1, i, ab3Var, context, false, true);
        this.P = ilaVar;
    }

    @Override // yj9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        nvb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, cpb.a(this.P.d.r));
    }
}
