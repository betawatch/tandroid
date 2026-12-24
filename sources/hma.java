// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hma extends zk9 {
    public final /* synthetic */ ima P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hma(int i, cb3 cb3Var, ima imaVar, Context context) {
        super(1, i, cb3Var, context, false, true);
        this.P = imaVar;
    }

    @Override // zk9
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        lwb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, cqb.a(this.P.d.r));
    }
}
