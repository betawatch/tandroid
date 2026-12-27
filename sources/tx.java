// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tx extends VideoPlayerHolderBase {
    public final /* synthetic */ ux a;

    public tx(ux uxVar) {
        this.a = uxVar;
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
        ux uxVar = this.a;
        uxVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = uxVar.P;
        if (pageblockvideo != null) {
            zu5 zu5Var = uxVar.a;
            fv6 fv6Var = zu5Var.H;
            long j = pageblockvideo.video_id;
            vx a = vx.a(zu5Var.x, uxVar);
            uxVar.c(a);
            fv6Var.k(j, a);
        }
    }
}
