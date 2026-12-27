// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
            xu5 xu5Var = uxVar.a;
            dv6 dv6Var = xu5Var.H;
            long j = pageblockvideo.video_id;
            vx a = vx.a(xu5Var.x, uxVar);
            uxVar.c(a);
            dv6Var.k(j, a);
        }
    }
}
