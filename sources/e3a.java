// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e3a extends p49 {
    public final /* synthetic */ st P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3a(int i, st stVar, e53 e53Var, Context context) {
        super(1, i, e53Var, context, false, true);
        this.P = stVar;
    }

    @Override // p49
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        v9b createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, w3b.a(((i3a) this.P.e).r));
    }
}
