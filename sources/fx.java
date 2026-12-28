// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fx extends VideoPlayerHolderBase {
    public final /* synthetic */ gx a;

    public fx(gx gxVar) {
        this.a = gxVar;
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
        gx gxVar = this.a;
        gxVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = gxVar.P;
        if (pageblockvideo != null) {
            kp5 kp5Var = gxVar.a;
            xo6 xo6Var = kp5Var.H;
            long j = pageblockvideo.video_id;
            hx a = hx.a(kp5Var.x, gxVar);
            gxVar.c(a);
            xo6Var.k(j, a);
        }
    }
}
