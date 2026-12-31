// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q7a extends d89 {
    public final /* synthetic */ st P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7a(int i, st stVar, j63 j63Var, Context context) {
        super(1, i, j63Var, context, false, true);
        this.P = stVar;
    }

    @Override // d89
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        efb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, b9b.a(((u7a) this.P.e).r));
    }
}
