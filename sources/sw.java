// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sw extends VideoPlayerHolderBase {
    public final /* synthetic */ tw a;

    public sw(tw twVar) {
        this.a = twVar;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return true;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
        if (this.firstFrameRendered) {
            return;
        }
        this.firstFrameRendered = true;
        tw twVar = this.a;
        twVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = twVar.M;
        if (pageblockvideo != null) {
            jo5 jo5Var = twVar.a;
            vn6 vn6Var = jo5Var.E;
            long j = pageblockvideo.video_id;
            uw a = uw.a(jo5Var.x, twVar);
            twVar.c(a);
            vn6Var.k(j, a);
        }
    }
}
