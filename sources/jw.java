// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            tm5 tm5Var = kwVar.a;
            bm6 bm6Var = tm5Var.E;
            long j = pageblockvideo.video_id;
            lw a = lw.a(tm5Var.x, kwVar);
            kwVar.c(a);
            bm6Var.k(j, a);
        }
    }
}
