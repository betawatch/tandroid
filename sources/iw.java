// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iw extends VideoPlayerHolderBase {
    public final /* synthetic */ jw a;

    public iw(jw jwVar) {
        this.a = jwVar;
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
        jw jwVar = this.a;
        jwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = jwVar.M;
        if (pageblockvideo != null) {
            rm5 rm5Var = jwVar.a;
            zl6 zl6Var = rm5Var.E;
            long j = pageblockvideo.video_id;
            kw a = kw.a(rm5Var.x, jwVar);
            jwVar.c(a);
            zl6Var.k(j, a);
        }
    }
}
