// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jw extends VideoPlayerHolderBase {
    public final /* synthetic */ kw a;

    public jw(kw kwVar) {
        this.a = kwVar;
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
        kw kwVar = this.a;
        kwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = kwVar.M;
        if (pageblockvideo != null) {
            an5 an5Var = kwVar.a;
            lm6 lm6Var = an5Var.E;
            long j = pageblockvideo.video_id;
            lw a = lw.a(an5Var.x, kwVar);
            kwVar.c(a);
            lm6Var.k(j, a);
        }
    }
}
